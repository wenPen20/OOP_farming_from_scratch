package resourceGame.view

import javafx.fxml.FXML
import scalafx.Includes.*
import resourceGame.MainApp


@FXML
class GameSceneRootLayoutController():

  @FXML
  def handleSettings(): Unit = {
    // show game settings when selected
    MainApp.showGameSettings()
  }

  @FXML
  def handleHelp(): Unit =
    ???

