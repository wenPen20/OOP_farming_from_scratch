package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML

@FXML
class GameSceneController():

  @FXML
  def handleClickFarm(action:ActionEvent): Unit = {
    //    currentMoneyLabel.text <== GameHandler().money.delegate.asString
    //    print(currentMoneyLabel.text.value)
    val currentMoney:Int = GameSceneRootLayoutController().currentMoneyLabel.getText.toInt
    val updatedMoney:Int = currentMoney - 100
    GameSceneRootLayoutController().currentMoneyLabel.setText(f"$updatedMoney")
  }

  def unlock(): Unit =
    ???

  def buy(): Unit =
    ???

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???


