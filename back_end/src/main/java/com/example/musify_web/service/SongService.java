package com.example.musify_web.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.musify_web.document.Song;
import com.example.musify_web.dto.SongListResponse;
import com.example.musify_web.dto.SongRequest;
import com.example.musify_web.repository.SongRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SongService {

    private final SongRepository songRepository;
    private final Cloudinary cloudinary;

    public Song addSong(SongRequest request) throws IOException {
        @SuppressWarnings("unchecked")
        Map<String, Object> audioUploadResult = cloudinary.uploader().upload(request.getAudioFile().getBytes(),
                ObjectUtils.asMap("resource_type", "video"));
        @SuppressWarnings("unchecked")
        Map<String, Object> imageUploadResult = cloudinary.uploader().upload(request.getImageFile().getBytes(),
                ObjectUtils.asMap("resource_type", "image"));

        Double durationSeconds = (Double) audioUploadResult.get("duration");
        String duration = formatDuration(durationSeconds);

        Song newSong = Song.builder()
                .name(request.getName())
                .desc(request.getDesc())
                .album(request.getAlbum())
                .image((String) imageUploadResult.get("secure_url"))
                .file((String) audioUploadResult.get("secure_url"))
                .duration(duration)
                .build();

        return songRepository.save(newSong);
    }

    private String formatDuration(Double durationSeconds) {
        if (durationSeconds == null || durationSeconds <= 0) {
            return "0:00";
        }

        int minutes = (int) (durationSeconds / 60);
        int seconds = (int) (durationSeconds % 60);

        return String.format("%d:%02d", minutes, seconds);
    }

    public SongListResponse getAllSongs() {
        return new SongListResponse(true, songRepository.findAll());
    }

    public Boolean removeSong(String id) {
        Song existingSong = songRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        songRepository.delete(existingSong);
        return true;
    }
}
