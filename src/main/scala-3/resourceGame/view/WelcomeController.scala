package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TextField
import resourceGame.model.Player
import resourceGame.util.{DialogBoxControl, ValidationCheckControl}
import resourceGame.{MainApp, util}
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.scene.control.{Alert, ButtonType}

@FXML
class WelcomeController():

  // MODEL PROPERTY
  @FXML private var usernameField: TextField = _
  @FXML private var passwordField: TextField = _

  @FXML
  def handleStart(action: ActionEvent): Unit =
    val username = usernameField.getText
    val password = passwordField.getText

    loginPlayer(username, password) match {
      case Left(errorNum) =>
        DialogBoxControl.registrationLoginDialog(errorNum, 2)
      case Right(player) =>
        welcomeStage.foreach(_.close())
        MainApp.currentPlayer = player
        MainApp.showMainMenu() // Call the main menu window
    }

  end handleStart

  @FXML
  def handleExit(action: ActionEvent): Unit = {

    // Confirmation alert before exiting application
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "You are about to exit game."
      contentText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()

    result match {
      case Some(ButtonType.OK) =>
        // Exit the application
        System.exit(0)
      case Some(ButtonType.Cancel) =>
        alert.close() // close alert
    }
  }

  @FXML
  def handleRegister(action: ActionEvent): Unit = {
    //  Show register window
    MainApp.showRegister()
  }

  // STAGE PROPERTY
  var welcomeStage: Option[Stage] = None

  // RETURN PROPERTIES
  def loginPlayer(username: String, password: String): Either[Int, Player] = {
    if (ValidationCheckControl.nullChecking(username) || ValidationCheckControl.nullChecking(password)) {
      Left(1)
    } else if (!ValidationCheckControl.usernameExist(username)) {
      Left(5)
    } else if (!ValidationCheckControl.detailsMatch(username, password)){
      Left(6)
    } else {
      val playerValue: Option[Player] = Player.getPlayerByUsername(username)
      playerValue match
        case Some(player) =>
          Right(player)
        case None =>
          Left(7)
    }
  }






