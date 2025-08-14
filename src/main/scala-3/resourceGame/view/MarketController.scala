package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.model.{Bean, Crop, Egg, Lettuce, Milk, Produce, Tomato, Turnip, Wheat}
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.stage.Stage

import scala.collection.mutable.ArrayBuffer

@FXML
class MarketController():

  //MODEL PROPERTY
  // current display number
  @FXML var wheatCount: Label = _
  @FXML var lettuceCount: Label = _
  @FXML var turnipCount: Label = _
  @FXML var tomatoCount: Label = _
  @FXML var beanCount: Label = _
  @FXML var eggCount: Label = _
  @FXML var milkCount: Label = _

  // item stock number when entering market
  @FXML var wheatStockCount: Label = _
  @FXML var lettuceStockCount: Label = _
  @FXML var turnipStockCount: Label = _
  @FXML var tomatoStockCount: Label = _
  @FXML var beanStockCount: Label = _
  @FXML var eggStockCount: Label = _
  @FXML var milkStockCount: Label = _

  var currentDisplayCount: List[Label] = _
  var currentStockCount: List[Label] = _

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

  def initializeMarket(currentCrops: ArrayBuffer[Crop], currentAnimalProduce: ArrayBuffer[Produce]): Unit = {

    currentDisplayCount = List[Label](wheatCount, lettuceCount, turnipCount, tomatoCount, beanCount, eggCount, milkCount)
    currentStockCount = List[Label](wheatStockCount, lettuceStockCount, turnipStockCount, tomatoStockCount, beanStockCount, eggStockCount, milkStockCount)
    val cropCounts = currentCrops.groupMapReduce(identity)(_ => 1)(_ + _) // modified from chatGPT
    val produceCounts = currentAnimalProduce.groupMapReduce(identity)(_ => 1)(_ + _) // modified from chatGPT

    wheatStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Wheat], cropCounts) ).delegate.asString()
    lettuceStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Lettuce], cropCounts) ).delegate.asString()
    turnipStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Turnip], cropCounts) ).delegate.asString()
    tomatoStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Tomato], cropCounts) ).delegate.asString()
    beanStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Bean], cropCounts) ).delegate.asString()
    eggStockCount.text <== ObjectProperty[Int]( produceCountForClass(classOf[Egg], produceCounts) ).delegate.asString()
    milkStockCount.text <== ObjectProperty[Int]( produceCountForClass(classOf[Milk], produceCounts) ).delegate.asString()

    currentDisplayCount.foreach(_.text <== StringProperty("0").delegate)
  }

  // modified from ChatGPT
  def cropCountForClass(cropClass: Class[_ <: Crop], cropCounts: Map[Crop, Int]): Int = {
    cropCounts.collectFirst {
      case (crop, count) if crop.getClass == cropClass => count
    }.getOrElse(0)
  }

  // modified from ChatGPT
  def produceCountForClass(produceClass: Class[_ <: Produce], produceCounts: Map[Produce, Int]): Int = {
    produceCounts.collectFirst {
      case (produce, count) if produce.getClass == produceClass => count
    }.getOrElse(0)
  }