package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.model.{Bean, Crop, Egg, Lettuce, Milk, Produce, Sellable, Tomato, Turnip, Wheat}
import scalafx.Includes.*
import scalafx.beans.property.ObjectProperty
import scalafx.stage.Stage

import scala.collection.mutable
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

  var trackChanges: mutable.Map[Sellable, Int] = mutable.Map[Sellable, Int]()
  var season: String = ""

  var returnMoney: Int = 0
  var cropBuffer: ArrayBuffer[Crop] = _
  var animalProduceBuffer: ArrayBuffer[Produce] = _

  // STAGE PROPERTY
  var marketStage: Option[Stage] = None

  // RETURN PROPERTY
  @FXML def handleDecWheat(): Unit = {
    checkMin(wheatCount, Wheat())
  }

  @FXML def handleIncWheat(): Unit = {
    checkMax(wheatCount, wheatStockCount.getText.toInt, Wheat())
  }

  @FXML def handleDecLettuce(): Unit = {
    checkMin(lettuceCount, Lettuce())
  }

  @FXML def handleIncLettuce(): Unit = {
    checkMax(lettuceCount, lettuceStockCount.getText.toInt, Lettuce())
  }

  @FXML def handleDecTurnip(): Unit = {
    checkMin(turnipCount, Turnip())
  }

  @FXML def handleIncTurnip(): Unit = {
    checkMax(turnipCount, turnipStockCount.getText.toInt, Turnip())
  }

  @FXML def handleDecTomato(): Unit = {
    checkMin(tomatoCount, Tomato())
  }

  @FXML def handleIncTomato(): Unit = {
    checkMax(tomatoCount, tomatoStockCount.getText.toInt, Tomato())
  }

  @FXML def handleDecBean(): Unit = {
    checkMin(beanCount, Bean())
  }

  @FXML def handleIncBean(): Unit = {
    checkMax(beanCount, beanStockCount.getText.toInt, Bean())
  }

  @FXML def handleDecEgg(): Unit = {
    checkMin(eggCount, Egg())
  }

  @FXML def handleIncEgg(): Unit = {
    checkMax(eggCount, eggStockCount.getText.toInt, Egg())
  }

  @FXML def handleDecMilk(): Unit = {
    checkMin(milkCount, Milk())
  }

  @FXML def handleIncMilk(): Unit = {
    checkMax(milkCount, milkStockCount.getText.toInt, Milk())
  }

  @FXML def handleSell(): Unit = {
    obtainSoldAmount()
    print(returnMoney)
    print(cropBuffer)
    print(animalProduceBuffer)
    marketStage.foreach(_.close())
  }

  @FXML def handleCancel(): Unit = {
    marketStage.foreach(_.close())
  }

  def initializeMarket(currentCrops: ArrayBuffer[Crop], currentAnimalProduce: ArrayBuffer[Produce], currentSeason: String): Unit = {

    cropBuffer = currentCrops
    animalProduceBuffer = currentAnimalProduce
    season = currentSeason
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

  def checkMax(label: Label, max: Int, sellable: Sellable): Unit = {
    val updatedValue = label.getText.toInt + 1
    if !(updatedValue > max) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
      trackChanges(sellable) = updatedValue
    }
  }

  def checkMin(label: Label, sellable: Sellable): Unit = {
    val updatedValue = label.getText.toInt - 1
    if !(updatedValue < 0) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
      trackChanges(sellable) = updatedValue
    }
  }

  def obtainSoldAmount(): Unit = {
    trackChanges.foreach {
      case (key, count) =>
        key match {
          case crop: Crop =>
            for (_ <- 1 to count) {
              val index = cropBuffer.indexOf(crop)
              if (index != -1) then{
                cropBuffer.remove(index)
              }
            }
            if crop.bestSeason == season then {
             returnMoney += crop.normalReturn + crop.bestSeasonBonus
            } else {
              returnMoney += crop.normalReturn
            }

          case produce: Produce =>
            for (_ <- 1 to count) {
              val index = animalProduceBuffer.indexOf(produce)
              if (index != -1) then{
                animalProduceBuffer.remove(index)
              }
            }
            returnMoney += produce.returns
        }
    }
  }

  def calculateSoldCrop(): Unit = {

  }