package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import scalafx.Includes.*
import scalafx.stage.Stage

@FXML
class MarketController():

  //MODEL PROPERTY
  @FXML var wheatCount: Label = _
  @FXML var lettuceCount: Label = _
  @FXML var turnipCount: Label = _
  @FXML var tomatoCount: Label = _
  @FXML var beanCount: Label = _
  @FXML var eggCount: Label = _
  @FXML var milkCount: Label = _

  // STAGE PROPERTY
  var marketStage: Option[Stage] = None

  // RETURN PROPERTY
  @FXML def handleDecWheat(): Unit = {}
  
  @FXML def handleIncWheat(): Unit = {}

  @FXML def handleDecLettuce(): Unit = {}

  @FXML def handleIncLettuce(): Unit = {}

  @FXML def handleDecTurnip(): Unit = {}

  @FXML def handleIncTurnip(): Unit = {}

  @FXML def handleDecTomato(): Unit = {}

  @FXML def handleIncTomato(): Unit = {}

  @FXML def handleDecBean(): Unit = {}

  @FXML def handleIncBean(): Unit = {}

  @FXML def handleDecEgg(): Unit = {}

  @FXML def handleIncEgg(): Unit = {}

  @FXML def handleDecMilk(): Unit = {}

  @FXML def handleIncMilk(): Unit = {}

  @FXML def handleSell(): Unit =
    marketStage.foreach(_.close())

  @FXML def handleCancel(): Unit =
    marketStage.foreach(_.close())