package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.MainApp
import resourceGame.util.DialogBoxControl
import scalafx.Includes.*
import scalafx.beans.property.StringProperty

@FXML
class MainMenuController():

  val dialogBoxControl: DialogBoxControl.type = DialogBoxControl

  // MODEL PROPERTY
  @FXML private var usernameLabel: Label = _

  // RETURN PROPERTIES
  @FXML
  def handleNewGame(action: ActionEvent): Unit = {
    // Start new game
    MainApp.showGameModeSelect()
  }

  @FXML
  def handleSettings(): Unit = {
    // show game settings when selected
    MainApp.showGameSettings()
  }
  
  @FXML
  def handleHowToPlay(action: ActionEvent): Unit = {
    // Show how to play page
    MainApp.showHowToPlay()
  }

  @FXML
  def handleLeaderboard(action: ActionEvent): Unit = {
    // Show leaderboard
    MainApp.showLeaderboard()
  }

  @FXML
  def handleAbout(action: ActionEvent): Unit = {
    // Show about page
    MainApp.showAbout()
  }

  @FXML
  def handleLogout(action: ActionEvent): Unit = {

    if dialogBoxControl.confirmExitQuitGame(2) then {
      MainApp.currentPlayer = null
      MainApp.showWelcome() // return to Welcome window
    }
  }

  def initializeMainMenu(): Unit = {
    usernameLabel.text <== StringProperty("     username: " + MainApp.currentPlayer.username.getValue).delegate
  }
