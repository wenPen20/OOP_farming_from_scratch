package resourceGame.view

import javafx.fxml.FXML
import resourceGame.util.DialogBoxControl
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.stage.Stage

@FXML
class GameSettingsController():

  var gameSettingsStage: Option[Stage] = None

  @FXML
  def handleReturn(): Unit = {
    // close the game settings modal
    gameSettingsStage.foreach(_.close())
  }

  @FXML
  def handleExitGame(): Unit =

    if DialogBoxControl.confirmExitQuitGame(3) then {
      // exit game application
      System.exit(0)
    }

