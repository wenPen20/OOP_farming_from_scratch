package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.TabPane
import scalafx.stage.Stage

@FXML
class HowToPlayController():

  @FXML var tabPane: TabPane = _
  
  // STAGE PROPERTY
  var howToPlayStage: Option[Stage] = None

  @FXML def handleClose(action: ActionEvent): Unit = {
    howToPlayStage.foreach(_.close())
  }

