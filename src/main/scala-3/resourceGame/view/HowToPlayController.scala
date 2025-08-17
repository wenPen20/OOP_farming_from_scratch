package resourceGame.view

import javafx.fxml.FXML
import resourceGame.MainApp

@FXML
class HowToPlayController():

  @FXML def handleReturnToMainMenu(): Unit = {
    MainApp.showMainMenu()
  }
    