import React, { useContext } from 'react'
import Register from './components/Register'
import Login from './components/Login'
import Display from './components/Display'
import AuthWrapper from './components/AuthWrapper'
import { Toaster } from 'react-hot-toast'
import { Sidebar } from 'lucide-react'
import Player from './components/Player'
import { PlayerContext } from './context/PlayerContext'

const App = () => {
  const { audioRef, track } = useContext(PlayerContext);
  return (
    <>
      <Toaster />
      <AuthWrapper>
        <div className="h-screen bg-black">
          <div className="h-[90%] flex">
            <Sidebar />
            <Display />
          </div>
          <Player />
          <audio
            ref={audioRef}
            src={track ? track.file : ""}
            preload="auto"
          ></audio>
        </div>
      </AuthWrapper>
    </>
  )
}

export default App