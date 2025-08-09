package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import scalafx.Includes.*
import resourceGame.MainApp
//import resourceGame.model.GameHandler
import scalafx.beans.property.{ObjectProperty, StringProperty}

@FXML
class GameSceneRootLayoutController():

  // fx:id labels
  @FXML var currentMoneyLabel: Label = _
  @FXML var currentWaterLabel: Label = _
  @FXML var currentFodderLabel: Label = _
  @FXML var currentSeasonLabel: Label = _

  @FXML var changeMoneyLabel: Label = _
  @FXML var changeWaterLabel: Label = _
  @FXML var changeFodderLabel: Label = _

  var initMoney = ObjectProperty[Int](1000)
  var initWater = ObjectProperty[Int](100)
  var initFodder = ObjectProperty[Int](0)
  var initSeason = StringProperty("Summer")
  var score = ObjectProperty[Int](0)

  
  def initializeGameResources(): Unit = {
    currentMoneyLabel.text <== initMoney.delegate.asString
    currentWaterLabel.text <== initWater.delegate.asString
    currentFodderLabel.text <== initFodder.delegate.asString
    currentSeasonLabel.text <== initSeason.delegate

    changeMoneyLabel.text <== 0.asString
    changeWaterLabel.text <== 0.asString
    changeFodderLabel.text <== 0.asString
  }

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
