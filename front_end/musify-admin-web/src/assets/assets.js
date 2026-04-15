import logo from './music.png'
import { Folder, List, Music, Plus } from 'lucide-react'

export const assets = {
    logo
}


export const SIDE_MENU_DATA= [
  {
    id: "01",
    label: "Add Song",
    icon: Music,
    path: '/add-song'
  },
  {
    id: "02",
    label: "List Songs",
    icon: List,
    path: '/list-songs'
  },
  {
    id: "03",
    label: "Add Album",
    icon: Plus,
    path: '/add-album'
  },
  {
    id: "04",
    label: "List Albums",
    icon: Folder,
    path: '/list-albums'
  }

];