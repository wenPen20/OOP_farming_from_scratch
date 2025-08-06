package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import resourceGame.MainApp
import scalafx.stage.Stage

@FXML
class MainMenuController():
  // MODEL PROPERTY

  // STAGE PROPERTY
  var mainMenuStage: Option[Stage] = None

  // RETURN PROPERTIES
  @FXML
  def handleNewGame(action: ActionEvent): Unit = {
    mainMenuStage.foreach(_.close())
    MainApp.showGameScene()
  }

  @FXML
  def handleHowToPlay(action: ActionEvent): Unit = {
    ???
  }

  @FXML
  def handleLeaderboard(action: ActionEvent): Unit = {
    ???
  }

  @FXML
  def handleAbout(action: ActionEvent): Unit = {
    // Show about page
    MainApp.showAbout()
  }

  @FXML
  def handleExit(action: ActionEvent): Unit = {
    // Exit the application
    System.exit(0)
  }

