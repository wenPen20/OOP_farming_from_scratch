package resourceGame.view

import javafx.fxml.FXML
import resourceGame.MainApp


@FXML
class GameSceneRootLayoutController():

  @FXML
  def handleSettings(): Unit = {
    // show game settings when selected
    MainApp.showGameSettings()
  }

  @FXML
  def handleHowToPlay(): Unit = {
    // show how to play page when selected
    MainApp.showHowToPlay()
  }
