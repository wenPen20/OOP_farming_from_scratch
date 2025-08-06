package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML

@FXML
class WelcomeController():

  // checks for null text values
  def nullChecking(x: String) = x == null || x.length == 0

  // MODEL PROPERTY


  // STAGE PROPERTY

  // RETURN PROPERTIES
  @FXML
  def handleStart(): Unit =
    // Call the main window


    ???

  @FXML
  def handleExit(action: ActionEvent): Unit = {
    // Exit the application
    System.exit(0)
  }