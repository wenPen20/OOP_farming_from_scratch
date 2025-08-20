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
  val soundControl: SoundControl.type = SoundControl

  val dialogBoxControl: DialogBoxControl.type = DialogBoxControl
  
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
      soundControl.pause()
      toggleMusicButton.text = "_Music Off" // underscore for mnemonic parsing
      volumeSlider.disable = true
    } else {
      soundControl.playBg()
      toggleMusicButton.text = "_Music On" // underscore for mnemonic parsing
      volumeSlider.disable = false
    }
    isPlaying = !isPlaying
  }

  @FXML
  def handleExitGame(): Unit =
    if dialogBoxControl.confirmExitQuitGame(3) then {
      // exit game application
      System.exit(0)
    }

  def initialize(): Unit = {
    volumeSlider.setMin(0)
    volumeSlider.setMax(1)

    volumeSlider.value = soundControl.currentVolume

    volumeSlider.value.onChange { (_, _, newValue) =>
      soundControl.setVolume(newValue.doubleValue())
    }

    toggleMusicButton.text = {
      if soundControl.isPlaying then {
        "_Music On" // underscore for mnemonic parsing
      } else {
        "_Music Off" // underscore for mnemonic parsing
      }
    }

  }
