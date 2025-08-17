package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import scalafx.stage.Stage

@FXML
class AboutController():
  // MODEL PROPERTY
  
  // STAGE PROPERTY
  var aboutStage: Option[Stage] = None
  
  // RETURN PROPERTY
  @FXML
  def handleBack(action: ActionEvent): Unit = {
    aboutStage.foreach(_.close())
  }