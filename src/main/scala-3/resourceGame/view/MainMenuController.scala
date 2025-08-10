package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import resourceGame.MainApp
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.stage.Stage

@FXML
class MainMenuController():

  // STAGE PROPERTY
  var mainMenuStage: Option[Stage] = None

  // RETURN PROPERTIES
  @FXML
  def handleNewGame(action: ActionEvent): Unit = {
    mainMenuStage.foreach(_.close())
    MainApp.showGameScene()
  }

  @FXML
  def handleHowToPlay(action: ActionEvent): Unit = {
    ???
  }

  @FXML
  def handleLeaderboard(action: ActionEvent): Unit = {
    ???
  }

  @FXML
  def handleAbout(action: ActionEvent): Unit = {
    // Show about page
    MainApp.showAbout()
  }

  @FXML
  def handleLogout(action: ActionEvent): Unit = {
    // Confirmation alert before returning to login page
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "You are about to log out."
      contentText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()

    result match {
      case Some(ButtonType.OK) =>
        MainApp.showWelcome() // return to Welcome window
      case Some(ButtonType.Cancel) =>
        alert.close() // close alert
    }
  }

