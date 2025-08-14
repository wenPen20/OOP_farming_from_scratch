package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.model.{Bean, Crop, Egg, Lettuce, Milk, Produce, Tomato, Turnip, Wheat}
import scalafx.Includes.*
import scalafx.beans.property.ObjectProperty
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

  lazy val currentDisplayCount = List[Label](wheatCount, lettuceCount, turnipCount, tomatoCount, beanCount, eggCount, milkCount)
  lazy val currentStockCount = List[Label](wheatStockCount, lettuceStockCount, turnipStockCount, tomatoStockCount, beanStockCount, eggStockCount, milkStockCount)

  // STAGE PROPERTY
  var marketStage: Option[Stage] = None

  // RETURN PROPERTY
  @FXML def handleDecWheat(): Unit = {
    checkMin(wheatCount)
  }

  @FXML def handleIncWheat(): Unit = {
    checkMax(wheatCount, wheatStockCount.getText.toInt)
  }

  @FXML def handleDecLettuce(): Unit = {
    checkMin(lettuceCount)
  }

  @FXML def handleIncLettuce(): Unit = {
    checkMax(wheatCount, lettuceStockCount.getText.toInt)
  }

  @FXML def handleDecTurnip(): Unit = {
    checkMin(turnipCount)
  }

  @FXML def handleIncTurnip(): Unit = {
    checkMax(wheatCount, turnipStockCount.getText.toInt)
  }

  @FXML def handleDecTomato(): Unit = {
    checkMin(tomatoCount)
  }

  @FXML def handleIncTomato(): Unit = {
    checkMax(wheatCount, tomatoStockCount.getText.toInt)
  }

  @FXML def handleDecBean(): Unit = {
    checkMin(beanCount)
  }

  @FXML def handleIncBean(): Unit = {
    checkMax(wheatCount, beanStockCount.getText.toInt)
  }

  @FXML def handleDecEgg(): Unit = {
    checkMin(eggCount)
  }

  @FXML def handleIncEgg(): Unit = {
    checkMax(wheatCount, eggStockCount.getText.toInt)
  }

  @FXML def handleDecMilk(): Unit = {
    checkMin(milkCount)
  }

  @FXML def handleIncMilk(): Unit = {
    checkMax(wheatCount, milkStockCount.getText.toInt)
  }

  @FXML def handleSell(): Unit = {
    marketStage.foreach(_.close())
  }

  @FXML def handleCancel(): Unit = {
    marketStage.foreach(_.close())
  }

  def initializeMarket(currentCrops: ArrayBuffer[Crop], currentAnimalProduce: ArrayBuffer[Produce]): Unit = {

    val cropCounts = currentCrops.groupMapReduce(identity)(_ => 1)(_ + _) // modified from chatGPT
    val produceCounts = currentAnimalProduce.groupMapReduce(identity)(_ => 1)(_ + _) // modified from chatGPT

    wheatStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Wheat], cropCounts) ).delegate.asString()
    lettuceStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Lettuce], cropCounts) ).delegate.asString()
    turnipStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Turnip], cropCounts) ).delegate.asString()
    tomatoStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Tomato], cropCounts) ).delegate.asString()
    beanStockCount.text <== ObjectProperty[Int]( cropCountForClass(classOf[Bean], cropCounts) ).delegate.asString()
    eggStockCount.text <== ObjectProperty[Int]( produceCountForClass(classOf[Egg], produceCounts) ).delegate.asString()
    milkStockCount.text <== ObjectProperty[Int]( produceCountForClass(classOf[Milk], produceCounts) ).delegate.asString()

    currentDisplayCount.foreach(_.text <== ObjectProperty[Int](0).delegate.asString())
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

  def checkMax(label: Label, max: Int): Unit = {
    val updatedValue = label.getText.toInt + 1
    if !(updatedValue > max) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
    }
  }

  def checkMin(label: Label): Unit = {
    val updatedValue = label.getText.toInt - 1
    if !(updatedValue < 0) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
    }
  }
