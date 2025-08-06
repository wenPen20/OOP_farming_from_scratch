package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TextField
import resourceGame.MainApp
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.scene.control.Alert

@FXML
class WelcomeController():

  @FXML private var usernameField: TextField = null

  // checks for null text values
  def nullChecking(x: String) = x == null || x.length == 0

  // input validator
  def isInputValid(): Boolean =
    var errorMessage = ""

    if (nullChecking(usernameField.text.value)) then
      errorMessage += "No valid username!"

    if errorMessage.length() == 0 then
      true // return true if no errors

    else
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(welcomeStage.get)
        title = "Invalid Inputs"
        headerText = "Please re-enter invalid fields."
        contentText = errorMessage
      alert.showAndWait()
      false // return false if errors occurred

  end isInputValid

  // MODEL PROPERTY

  // STAGE PROPERTY
  var welcomeStage: Option[Stage] = None

  // RETURN PROPERTIES
  var clicked = false
  @FXML
  def handleStart(action: ActionEvent): Unit = {

    if isInputValid() then
      clicked = true
      welcomeStage.foreach(_.close())

      MainApp.showMainMenu()  // Call the main menu window
    end if
  }

  @FXML
  def handleExit(action: ActionEvent): Unit = {
    // Exit the application
    System.exit(0)
  }