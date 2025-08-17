package resourceGame.view

import javafx.fxml.FXML
import resourceGame.MainApp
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

    // Confirmation alert before returning to login page
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "You are about to exit game."
      contentText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()

    result match {
      case Some(ButtonType.OK) =>
        // exit game application
        System.exit(0)
      case Some(ButtonType.Cancel) =>
        alert.close() // close alert
    }

