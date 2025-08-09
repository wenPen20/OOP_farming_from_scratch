package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import scalafx.Includes.*
import resourceGame.MainApp

@FXML
class GameSceneRootLayoutController():
  
  // fx:id labels
  @FXML private var currentMoneyLabel: Label = null
  @FXML private var currentWaterLabel: Label = null
  @FXML private var currentFodderLabel: Label = null
  @FXML private var currentSeasonLabel: Label = null

  @FXML private var changeMoneyLabel: Label = null
  @FXML private var changeWaterLabel: Label = null
  @FXML private var changeFodderLabel: Label = null

  @FXML
  def handleSettings(): Unit = {
    // show game settings when selected
    MainApp.showGameSettings()
  }

  @FXML
  def handleHelp(): Unit =
    ???

  @FXML
  def handleMoneyLabel(): Unit =
    ???
