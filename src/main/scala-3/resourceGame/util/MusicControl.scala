package resourceGame.util

import javafx.scene.media.{Media, MediaPlayer}
import scalafx.Includes.*

object MusicControl:

  var mediaPlayer: Option[MediaPlayer] = None
  var currentVolume: Double = 0.3

  def loadMusic(musicPath: String): Unit = {
    val media = new Media(getClass.getResource(musicPath).toExternalForm)
    mediaPlayer = Some(new MediaPlayer(media))
    mediaPlayer.foreach { mediaPlayer =>
      mediaPlayer.setVolume(currentVolume)
      mediaPlayer.play() //when load music is called, play music automatically
    }
  }

  def play(): Unit = { // play music
    mediaPlayer.foreach(_.play())
  }

  def pause(): Unit = {
    mediaPlayer.foreach(_.pause())
  }

  def stop(): Unit = {
    mediaPlayer.foreach(_.stop())
    mediaPlayer = None
  }

  def setVolume(volume: Double): Unit = {
    currentVolume = volume
    mediaPlayer.foreach(_.setVolume(volume))
  }

  def isPlaying: Boolean = mediaPlayer.exists(_.status() == MediaPlayer.Status.PLAYING)
  
end MusicControl
