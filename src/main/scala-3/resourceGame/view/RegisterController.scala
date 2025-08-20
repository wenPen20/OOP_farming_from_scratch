package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{Button, Control, TextField}
import javafx.scene.input.KeyEvent
import resourceGame.model.Player
import resourceGame.util.{DialogBoxControl, ValidationCheckControl}
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.beans.property.ObjectProperty

@FXML
class RegisterController():

  // MODEL PROPERTY
  @FXML private var newUsernameField: TextField = _
  @FXML private var newPasswordField: TextField = _
  @FXML private var registerButton: Button = _

  @FXML
  def handleRegister(action: ActionEvent): Unit = {
    val username = newUsernameField.getText
    val password = newPasswordField.getText

    registerPlayer(username, password) match {
      case Left(errorNum) =>
        dialogBoxControl.registrationLoginDialog(errorNum, 2)
      case Right(player) =>
        dialogBoxControl.registrationLoginDialog(1, 1)
        registerStage.foreach(_.close())
    }
  }

  @FXML
  def handleCancel(action: ActionEvent): Unit = {
    registerStage.foreach(_.close())
  }

  val dialogBoxControl: DialogBoxControl.type = DialogBoxControl
  private val validationCheckControl: ValidationCheckControl.type = ValidationCheckControl

  // STAGE PROPERTY
  var registerStage: Option[Stage] = None

  // RETURN PROPERTY

  def initializeRegister(): Unit = {
    setFocusOnEnter(newUsernameField, newPasswordField)
    setFocusOnEnter(newPasswordField, registerButton)
  }
  
  // register fields checking, modified from ChatGPT
  def registerPlayer(username: String, password: String): Either[Int, Player] = {
    if (validationCheckControl.nullChecking(username) || validationCheckControl.nullChecking(password)) {
      Left(1)
    } else if (!validationCheckControl.validCharacterUsername(username)) {
      Left(2)
    } else if (validationCheckControl.usernameExist(username)) {
      Left(3)
    } else if (!validationCheckControl.isValidPassword(password)) {
      Left(4)
    } else {
      val player = new Player(username, password)
      player.highestScore = ObjectProperty[Int](0)
      player.save()
      Right(player)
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
