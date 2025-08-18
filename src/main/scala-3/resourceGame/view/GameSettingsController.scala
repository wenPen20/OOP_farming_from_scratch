package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{Slider, ToggleButton}
import resourceGame.util.{DialogBoxControl, MusicControl}
import scalafx.Includes.*
import scalafx.stage.Stage

@FXML
class GameSettingsController():

  // MODEL PROPERTY
  // music button
  @FXML var toggleMusicButton: ToggleButton = _
  // volume slider
  @FXML var volumeSlider: Slider = _

  // music check
  var isPlaying: Boolean = MusicControl.isPlaying
  var musicControl = MusicControl

  // STAGE PROPERTY
  var gameSettingsStage: Option[Stage] = None

  // RETURN PROPERTY
  @FXML
  def handleReturn(): Unit = {
    // close the game settings modal
    gameSettingsStage.foreach(_.close())
  }

  @FXML def handleToggleMusic(): Unit = {
    if isPlaying then {
      musicControl.pause()
      toggleMusicButton.text = "Music Off"
    } else {
      musicControl.play()
      toggleMusicButton.text = "Music On"
    }
    isPlaying = !isPlaying
  }

  @FXML
  def handleExitGame(): Unit =
    if DialogBoxControl.confirmExitQuitGame(3) then {
      // exit game application
      System.exit(0)
    }

  def initialize(): Unit = {
    volumeSlider.setMin(0)
    volumeSlider.setMax(1)

    volumeSlider.value = musicControl.currentVolume

    volumeSlider.value.onChange { (_, _, newValue) =>
      musicControl.setVolume(newValue.doubleValue())
    }

    toggleMusicButton.text = {
      if musicControl.isPlaying then {
        "Music On"
      } else {
        "Music Off"
      }
    }

  }
