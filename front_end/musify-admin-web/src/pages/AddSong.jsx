import React, { useEffect, useState } from 'react'
import DashboardLayout from '../layout/DashboardLayout'
import { albumsAPI, songsAPI } from '../services/apiService';
import toast from 'react-hot-toast';
import { Check, Music, Image as ImageIcon } from 'lucide-react';

const AddSong = () => {
    const [image, setImage] = useState(false);
    const [song, setSong] = useState(false);
    const [name, setName] = useState("");
    const [desc, setDesc] = useState("");
    const [album, setAlbum] = useState("none");
    const [loading, setLoading] = useState(false);
    const [albumData, setAlbumData] = useState([]);

    const onSubmitHandler = async (e) => {
        e.preventDefault();
        setLoading(true);
        try {
            const formData = new FormData();
            const request = { name, desc, album };

            formData.append("request", JSON.stringify(request));
            formData.append("audio", song);
            formData.append("image", image);

            const response = await songsAPI.add(formData);

            if (response.status === 201) {
                toast.success("Song added!");
                setName("");
                setDesc("");
                setImage(false);
                setSong(false);
                setAlbum("none");
            } else {
                toast.error("Something went wrong");
            }
        } catch (error) {
            toast.error("Something went wrong");
        } finally {
            setLoading(false);
        }
    };

    const loadAlbumData = async () => {
        try {
            const response = await albumsAPI.list();
            setAlbumData(response.data.albums);
        } catch (error) {
            toast.error("Failed to load albums");
        }
    };

    useEffect(() => {
        loadAlbumData();
    }, []);

    return (
        <DashboardLayout activeMenu="Add Song">
            {
                loading ? (
                    <div className="grid place-items-center min-h-[80vh]"></div>
                ) : (
                    <form onSubmit={onSubmitHandler} className="flex flex-col gap-8 text-gray-600 mt-5">

                        {/* Upload song */}
                        <div className="flex flex-col gap-4">
                            <p>Upload Song</p>
                            <input
                                onChange={(e) => setSong(e.target.files[0])}
                                type="file"
                                accept="audio/*"
                                id="song"
                                hidden
                            />
                            <label
                                htmlFor="song"
                                className="flex items-center justify-center w-16 h-16 border-2 border-dashed border-gray-400 rounded-lg cursor-pointer hover:border-green-400 transition-colors">
                                {song ? (
                                    <Check className="w-8 h-8 text-green-500" />
                                ) : (
                                    <Music className="w-8 h-8 text-gray-500" />
                                )}
                            </label>
                        </div>

                        {/* Upload image */}
                        <div className="flex flex-col gap-4">
                            <p>Upload Image</p>
                            <input
                                onChange={(e) => setImage(e.target.files[0])}
                                type="file"
                                accept="image/*"
                                id="image"
                                hidden
                            />
                            <label
                                htmlFor="image"
                                className="flex items-center justify-center w-16 h-16 border-2 border-dashed border-gray-400 rounded-lg cursor-pointer hover:border-green-400 transition-colors overflow-hidden">
                                {image ? (
                                    <img
                                        src={URL.createObjectURL(image)}
                                        alt="Preview"
                                        className="w-full h-full object-cover"
                                    />
                                ) : (
                                    <ImageIcon className="w-8 h-8 text-gray-500" />
                                )}
                            </label>
                        </div>

                        {/* Song name */}
                        <input
                            type="text"
                            placeholder="Song name"
                            value={name}
                            onChange={(e) => setName(e.target.value)}
                            className="border p-2"
                        />

                        {/* Description */}
                        <input
                            type="text"
                            placeholder="Description"
                            value={desc}
                            onChange={(e) => setDesc(e.target.value)}
                            className="border p-2"
                        />

                        {/* Album */}
                        <select
                            value={album}
                            onChange={(e) => setAlbum(e.target.value)}
                            className="border p-2 w-[150px]"
                        >
                            <option value="none">None</option>
                            {albumData.map((item, index) => (
                                <option value={item._id} key={index}>
                                    {item.name}
                                </option>
                            ))}
                        </select>

                        <button className="bg-green-500 text-white px-6 py-2">
                            ADD
                        </button>
                    </form>
                )
            }
        </DashboardLayout>
    )
}

export default AddSong;