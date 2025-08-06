package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import resourceGame.MainApp
import scalafx.stage.Stage

@FXML
class WelcomeController():

  // checks for null text values
  def nullChecking(x: String) = x == null || x.length == 0

  // MODEL PROPERTY
  
  // STAGE PROPERTY
  var stage: Option[Stage] = None
  
  // RETURN PROPERTIES
  var clicked = false
  @FXML
  def handleStart(): Unit = {
    
    clicked = true
    stage.foreach(_.close())
    // Call the main window
    MainApp.showHome()
  }
  
  @FXML
  def handleExit(action: ActionEvent): Unit = {
    // Exit the application
    System.exit(0)
  }