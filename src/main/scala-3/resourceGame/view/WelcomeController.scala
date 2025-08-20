package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{Button, Control, TextField}
import javafx.scene.input.KeyEvent
import resourceGame.model.Player
import resourceGame.util.{DialogBoxControl, ValidationCheckControl}
import resourceGame.{MainApp, util}
import scalafx.stage.Stage

@FXML
class WelcomeController():

  // MODEL PROPERTY
  @FXML private var usernameField: TextField = _
  @FXML private var passwordField: TextField = _
  @FXML private var startButton: Button = _

  @FXML
  def handleStart(action: ActionEvent): Unit =
    val username = usernameField.getText
    val password = passwordField.getText

    loginPlayer(username, password) match {
      case Left(errorNum) =>
        dialogBoxControl.registrationLoginDialog(errorNum, 2)
      case Right(player) =>
        welcomeStage.foreach(_.close())
        MainApp.currentPlayer = player
        MainApp.showMainMenu() // Call the main menu window
    }

  end handleStart

  @FXML
  def handleExit(action: ActionEvent): Unit = {

    if dialogBoxControl.confirmExitQuitGame(3) then {
      // exit game application
      System.exit(0)
    }
  }

  @FXML
  def handleRegister(action: ActionEvent): Unit = {
    //  Show register window
    MainApp.showRegister()
  }

  val dialogBoxControl: DialogBoxControl.type = DialogBoxControl
  private val validationCheckControl: ValidationCheckControl.type = ValidationCheckControl

  // STAGE PROPERTY
  private var welcomeStage: Option[Stage] = None

  // RETURN PROPERTIES
  def initializeWelcome(): Unit = {
    setFocusOnEnter(usernameField, passwordField)
    setFocusOnEnter(passwordField, startButton)
  }

  // modified from ChatGPT
  private def loginPlayer(username: String, password: String): Either[Int, Player] = {
    if (validationCheckControl.nullChecking(username) || validationCheckControl.nullChecking(password)) {
      Left(1)
    } else if (!validationCheckControl.usernameExist(username)) {
      Left(5)
    } else if (!validationCheckControl.detailsMatch(username, password)){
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

  // have cursor set to next control object when pressing enter, modified from ChatGPT
  def setFocusOnEnter(currentObject: Control, nextObject: Control): Unit = {
    currentObject.setOnKeyPressed((keyEvent: KeyEvent) => {
      if (keyEvent.getCode.toString == "ENTER") {
        nextObject.requestFocus() // Move focus to the next TextField
      }
    })
  }

