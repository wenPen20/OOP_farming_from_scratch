package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML

@FXML
class RootLayoutController():
  @FXML
  def handleClose(action: ActionEvent): Unit =
    System.exit(0)