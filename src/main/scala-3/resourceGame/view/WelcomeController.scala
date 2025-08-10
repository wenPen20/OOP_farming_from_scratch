package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TextField
import resourceGame.MainApp
import scalafx.stage.Stage
import scalafx.Includes.*
import scalafx.scene.control.{Alert, ButtonType}

@FXML
class WelcomeController():

  @FXML private var usernameField: TextField = null
  @FXML private var passwordField: TextField = null

  // checks for null text values
  def nullChecking(x: String) = x == null || x.length == 0

  // input validator
  def isInputValid(): Boolean =
    var errorMessage = ""

    if (nullChecking(usernameField.text.value)) then
      errorMessage += "No valid username!\n"
    if (nullChecking(passwordField.text.value)) then
      errorMessage += "No valid password!\n"

    if errorMessage.length() == 0 then
      true // return true if no errors

    else
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(MainApp.stage)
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
  def handleStart(action: ActionEvent): Unit =

    if isInputValid() then
      clicked = true
      welcomeStage.foreach(_.close())

      MainApp.showMainMenu()  // Call the main menu window
    end if

  end handleStart

  @FXML
  def handleExit(action: ActionEvent): Unit =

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

  end handleExit

  @FXML
  def handleRegister(action: ActionEvent): Unit = 
    //  Show register window
    MainApp.showRegister()
  
  end handleRegister