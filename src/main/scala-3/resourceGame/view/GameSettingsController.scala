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
  var musicControl: SoundControl.type = SoundControl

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
      toggleMusicButton.text = "_Music Off" // underscore for mnemonic parsing
      volumeSlider.disable = true
    } else {
      musicControl.playBg()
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

    volumeSlider.value = musicControl.currentVolume

    volumeSlider.value.onChange { (_, _, newValue) =>
      musicControl.setVolume(newValue.doubleValue())
    }

    toggleMusicButton.text = {
      if musicControl.isPlaying then {
        "_Music On" // underscore for mnemonic parsing
      } else {
        "_Music Off" // underscore for mnemonic parsing
      }
    }

  }
