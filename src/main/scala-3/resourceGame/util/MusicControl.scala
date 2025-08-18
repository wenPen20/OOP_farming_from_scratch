package resourceGame.util

import javafx.scene.media.{Media, MediaPlayer}
import scalafx.Includes.*

object MusicControl: //modified from chatGPT

  var mediaPlayer: Option[MediaPlayer] = None
  var currentVolume: Double = 0.1

  def loadMusic(musicPath: String): Unit = {
    mediaPlayer.foreach(_.dispose()) // removes old soundtrack
    val media = new Media(getClass.getResource(musicPath).toExternalForm)
    mediaPlayer = Some(new MediaPlayer(media))
    mediaPlayer.foreach { mediaPlayer =>
      mediaPlayer.setVolume(currentVolume)
      mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE) // loop soundtrack
      mediaPlayer.play() //when load music is called, play music automatically
    }
  }

  def play(): Unit = { // play music
    mediaPlayer.foreach(_.setCycleCount(MediaPlayer.INDEFINITE)) // loop soundtrack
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
