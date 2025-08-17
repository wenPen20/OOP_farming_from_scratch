package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TextField
import resourceGame.model.Player
import resourceGame.util.{DialogBox, ValidationCheck}
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.scene.control.Alert

@FXML
class RegisterController():

  // MODEL PROPERTY
  @FXML private var newUsernameField: TextField = _
  @FXML private var newPasswordField: TextField = _

  @FXML
  def handleConfirm(action: ActionEvent): Unit = {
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

  val dialogBoxControl = new DialogBox

  // STAGE PROPERTY
  var registerStage: Option[Stage] = None

  // RETURN PROPERTY

  // checks for null text values
  def nullChecking(input: String): Boolean = input == null || input.trim.isEmpty // returns true if empty

  def registerPlayer(username: String, password: String): Either[Int, Player] = {
    if (ValidationCheck.nullChecking(username) || ValidationCheck.nullChecking(password)) {
      Left(1)
    } else if (!ValidationCheck.validCharacterUsername(username)) {
      Left(2)
    } else if (ValidationCheck.usernameExist(username)) {
      Left(3)
    } else if (!ValidationCheck.isValidPassword(password)) {
      Left(4)
    } else {
      val player = new Player(username, password)
      print(player.username.value + " " + player.password.value)
//      player.save()
      Right(player)
    }
  }
