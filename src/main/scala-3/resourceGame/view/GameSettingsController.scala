package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{Slider, ToggleButton}
import resourceGame.util.{DialogBoxControl, SoundControl}
import scalafx.Includes.*
import scalafx.stage.Stage

@FXML
class GameSettingsController():

  // MODEL PROPERTY
  // music button
  @FXML private var toggleMusicButton: ToggleButton = _
  // volume slider
  @FXML private var volumeSlider: Slider = _

  // music check
  private var isPlaying: Boolean = SoundControl.isPlaying
  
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
      SoundControl.pause()
      toggleMusicButton.text = "_Music Off" // underscore for mnemonic parsing
      volumeSlider.disable = true
    } else {
      SoundControl.playBg()
      toggleMusicButton.text = "_Music On" // underscore for mnemonic parsing
      volumeSlider.disable = false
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

    volumeSlider.value = SoundControl.currentVolume

    volumeSlider.value.onChange { (_, _, newValue) =>
      SoundControl.setVolume(newValue.doubleValue())
    }

    toggleMusicButton.text = {
      if isPlaying then {
        "_Music On" // underscore for mnemonic parsing
      } else {
        "_Music Off" // underscore for mnemonic parsing
      }
    }

    volumeSlider.disable = {
      if isPlaying then {
        false
      } else {
        true
      }
    }

  }
