package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.Label
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}

@FXML
class GameSceneController():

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
  def handleClickFarm(action:ActionEvent): Unit = {
    //    currentMoneyLabel.text <== GameHandler().money.delegate.asString
    //    print(currentMoneyLabel.text.value)
    val currentMoney:Int = currentMoneyLabel.getText.toInt
    val updatedMoney:Int = currentMoney - 100
    currentMoneyLabel.text <== updatedMoney.asString
  }

  def unlock(): Unit =
    ???

  def buy(): Unit =
    ???

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???


