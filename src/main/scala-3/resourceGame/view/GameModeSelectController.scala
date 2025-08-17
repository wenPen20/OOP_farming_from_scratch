package resourceGame.view

import javafx.fxml.FXML
import resourceGame.MainApp
import scalafx.stage.Stage

@FXML
class GameModeSelectController():

  @FXML def handleFreePlay(): Unit = {
    // start in free play mode
    MainApp.showGameScene(1)
    gameModeSelectStage.foreach(_.close())
  }

  @FXML def handleNormalPlay(): Unit = {
    // start in normal mode
    MainApp.showGameScene(2)
    gameModeSelectStage.foreach(_.close())
  }

  @FXML def handleClose(): Unit = {
    // close stage
    gameModeSelectStage.foreach(_.close())
  }

  // STAGE PROPERTY
  var gameModeSelectStage: Option[Stage] = None