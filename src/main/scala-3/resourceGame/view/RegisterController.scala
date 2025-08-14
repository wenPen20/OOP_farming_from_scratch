package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TextField
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.scene.control.Alert

@FXML
class RegisterController():

  @FXML private var newUsernameField: TextField = null
  @FXML private var newPasswordField: TextField = null

  // checks for null text values
  def nullChecking(x: String) = x == null || x.length == 0

  // input validator
  def isInputValid(): Boolean =
    var errorMessage = ""

    if (nullChecking(newUsernameField.text.value)) then
      errorMessage += "No valid username!\n"
    if (nullChecking(newPasswordField.text.value)) then
      errorMessage += "No valid password!\n"

    if errorMessage.length() == 0 then
      true // return true if no errors

    else
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(registerStage.get)
        title = "Invalid Inputs"
        headerText = "Please re-enter invalid fields."
        contentText = errorMessage
      alert.showAndWait()
      false // return false if errors occurred

  end isInputValid

  // MODEL PROPERTY

  // STAGE PROPERTY
  var registerStage: Option[Stage] = None

  // RETURN PROPERTY
  var clicked = false
  @FXML
  def handleConfirm(action: ActionEvent): Unit = {
    clicked = true
    if isInputValid() then
      clicked = true
      registerStage.foreach(_.close())
  }

  @FXML
  def handleCancel(action: ActionEvent): Unit = {
    registerStage.foreach(_.close())
  }