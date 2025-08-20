package resourceGame.util

import javafx.scene.media.{Media, MediaPlayer}
import scalafx.Includes.*

object SoundControl: //modified from chatGPT

  private var mediaPlayer: Option[MediaPlayer] = None
  var currentVolume: Double = 0.1
  private var currentStageNum: Int = 0

  def loadMusic(musicPath: String, stageNum: Int): Unit = {
    if !(currentStageNum == stageNum) then {
      currentStageNum = stageNum
      mediaPlayer.foreach(_.dispose()) // removes old soundtrack
      val media = new Media(getClass.getResource(musicPath).toExternalForm)
      mediaPlayer = Some(new MediaPlayer(media))
      mediaPlayer.foreach { mediaPlayer =>
        mediaPlayer.setVolume(currentVolume)
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE) // loop soundtrack
        mediaPlayer.play() //when load music is called, play music automatically
      }
    }
  }

  def playBg(): Unit = { // play music
    mediaPlayer.foreach(_.setCycleCount(MediaPlayer.INDEFINITE)) // loop soundtrack
    mediaPlayer.foreach(_.play())
  }

  def loadSoundEffect(musicPath: String): Unit = {  // unused method, for future use when sound effects are implemented
    val media = new Media(getClass.getResource(musicPath).toExternalForm)
    mediaPlayer = Some(new MediaPlayer(media))
    mediaPlayer.foreach { mediaPlayer =>
      mediaPlayer.setVolume(currentVolume)
      mediaPlayer.play() //when load music is called, play music automatically
    }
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
  
end SoundControl
