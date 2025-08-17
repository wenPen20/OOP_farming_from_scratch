package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import scalafx.stage.Stage

@FXML
class HowToPlayController():

  // STAGE PROPERTY
  var howToPlayStage: Option[Stage] = None

  @FXML def handleClose(action: ActionEvent): Unit = {
    howToPlayStage.foreach(_.close())
  }

