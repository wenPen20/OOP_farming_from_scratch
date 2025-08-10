package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.MainApp
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.scene.control.Alert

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

  def checkCurrentResource(amount: Int): Boolean = {
    var isValid = false

    // prevent resource from going below zero
    if amount < 0 then
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(MainApp.stage)
        title = "Insufficient Resource"
        headerText = "You do not have enough resources to perform this action."
      alert.showAndWait()
    else
      isValid = true

    isValid
  }

  // update change display values
  def updateChangeLabel(labelNumber: Int, changeValue: Int): Unit = {
    labelNumber match {
      case 1 =>
        val currentMoneyChange: Int = changeMoneyLabel.getText.toInt
        val updatedMoneyChange: Int = currentMoneyChange + changeValue
        val updatedChangeProperty = ObjectProperty[Int](updatedMoneyChange)
        changeMoneyLabel.text <== updatedChangeProperty.delegate.asString
      case 2 =>
        val currentWaterChange: Int = changeWaterLabel.getText.toInt
        val updatedWaterChange: Int = currentWaterChange + changeValue
        val updatedChangeProperty = ObjectProperty[Int](updatedWaterChange)
        changeWaterLabel.text <== updatedChangeProperty.delegate.asString
      case 3 =>
        val currentFodderChange: Int = changeFodderLabel.getText.toInt
        val updatedFodderChange: Int = currentFodderChange + changeValue
        val updatedChangeProperty = ObjectProperty[Int](updatedFodderChange)
        changeFodderLabel.text <== updatedChangeProperty.delegate.asString
    }
  }

  @FXML
  def handleClickFarm(): Unit = {
    val currentMoney: Int = currentMoneyLabel.getText.toInt
    val updatedMoney: Int = currentMoney - 100
    if checkCurrentResource(updatedMoney) then
      val updatedMoneyProperty = ObjectProperty[Int](updatedMoney)
      currentMoneyLabel.text <== updatedMoneyProperty.delegate.asString
      updateChangeLabel(1, updatedMoney - currentMoney)
  }

  def unlock(): Unit =
    ???

  def buy(): Unit =
    ???

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???


