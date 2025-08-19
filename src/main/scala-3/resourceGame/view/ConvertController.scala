package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.Label
import resourceGame.model.{Bean, Crop, Lettuce, Sellable, Tomato, Turnip, Wheat}
import scalafx.Includes.*
import scalafx.beans.property.ObjectProperty
import scalafx.stage.Stage

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

@FXML
class ConvertController():

  // MODEL PROPERTY
  // current display number
  @FXML var wheatCount: Label = _
  @FXML var lettuceCount: Label = _
  @FXML var turnipCount: Label = _
  @FXML var tomatoCount: Label = _
  @FXML var beanCount: Label = _

  // item stock number when entering convert
  @FXML var wheatStockCount: Label = _
  @FXML var lettuceStockCount: Label = _
  @FXML var turnipStockCount: Label = _
  @FXML var tomatoStockCount: Label = _
  @FXML var beanStockCount: Label = _

  // information label
  @FXML private var fodderValueLabel: Label = _

  // initialize lists for easy group access
  lazy val currentDisplayCounts: List[Label] = List[Label](wheatCount, lettuceCount, turnipCount, tomatoCount, beanCount)
  lazy val currentStockCounts: List[Label] = List[Label](wheatStockCount, lettuceStockCount, turnipStockCount, tomatoStockCount, beanStockCount)

  // initialize variables
  var trackChanges: mutable.Map[Sellable, Int] = mutable.Map[Sellable, Int]()
  var mainController: GameSceneController = _ // reference to main controller

  // initialize return variables and current game data information
  var returnFodder, displayFodder, totalConvertedCount, cropsStockCount: Int = 0
  var cropBuffer: ArrayBuffer[Crop] = _

  // STAGE PROPERTY
  var convertStage: Option[Stage] = None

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

  @FXML def handleConvert(): Unit = {
    obtainFodderAmount()
    mainController.convertFodderReturnVal = returnFodder
    totalConvertedCount = cropsStockCount - cropBuffer.length
    mainController.convertItemsConvertedReturnVal += totalConvertedCount
    mainController.updateResourceLabel(mainController.currentFodderLabel, mainController.convertFodderReturnVal)
    convertStage.foreach(_.close())
  }

  @FXML def handleCancel(): Unit = {
    convertStage.foreach(_.close())
  }

  def initializeConvert(currentCrops: ArrayBuffer[Crop]): Unit = {

    // initialize variables
    cropBuffer = currentCrops
    fodderValueLabel.text <== ObjectProperty[Int](0).delegate.asString()

    // count number of items in cropBuffer to get number of items converted
    cropsStockCount = cropBuffer.length

    // get stock number
    val cropCounts = currentCrops.groupMapReduce(identity)(_ => 1)(_ + _) // modified from chatGPT

    wheatStockCount.text <== ObjectProperty[Int](cropCountForClass(classOf[Wheat], cropCounts)).delegate.asString()
    lettuceStockCount.text <== ObjectProperty[Int](cropCountForClass(classOf[Lettuce], cropCounts)).delegate.asString()
    turnipStockCount.text <== ObjectProperty[Int](cropCountForClass(classOf[Turnip], cropCounts)).delegate.asString()
    tomatoStockCount.text <== ObjectProperty[Int](cropCountForClass(classOf[Tomato], cropCounts)).delegate.asString()
    beanStockCount.text <== ObjectProperty[Int](cropCountForClass(classOf[Bean], cropCounts)).delegate.asString()

    // initialize display numbers to 0
    currentDisplayCounts.foreach(_.text <== ObjectProperty[Int](0).delegate.asString())
  }

  // modified from ChatGPT
  def cropCountForClass(cropClass: Class[_ <: Crop], cropCounts: Map[Crop, Int]): Int = {
    cropCounts.collectFirst {
      case (crop, count) if crop.getClass == cropClass => count
    }.getOrElse(0)
  }

  def checkMax(label: Label, max: Int, sellable: Sellable): Unit = {
    val updatedValue = label.getText.toInt + 1
    if !(updatedValue > max) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
      trackChanges(sellable) = updatedValue
      calculateFodderValue(sellable, true)
    }
  }

  def checkMin(label: Label, sellable: Sellable): Unit = {
    val updatedValue = label.getText.toInt - 1
    if !(updatedValue < 0) then {
      label.text <== ObjectProperty[Int](updatedValue).delegate.asString()
      trackChanges(sellable) = updatedValue
      calculateFodderValue(sellable, false)
    }
  }

  private def obtainFodderAmount(): Unit = {
    trackChanges.foreach {
      case (key, count) =>
        key match {
          case crop: Crop =>
            for (_ <- 1 to count) {
              val index = cropBuffer.indexOf(crop)
              if (index != -1) then {
                cropBuffer.remove(index)
              }
            }
            returnFodder += crop.fodderValue * count
        }
    }
  }

  private def calculateFodderValue(sellable: Sellable, isAdd: Boolean): Unit = {
    sellable match
      case crop: Crop =>
        if isAdd then {
          displayFodder += crop.fodderValue
        } else {
          displayFodder -= crop.fodderValue
        }
    fodderValueLabel.text <== ObjectProperty[Int](displayFodder).delegate.asString()
  }
