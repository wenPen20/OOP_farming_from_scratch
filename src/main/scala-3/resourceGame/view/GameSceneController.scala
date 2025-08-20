package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{ComboBox, Label}
import javafx.scene.image.ImageView
import javafx.scene.layout.{Background, BackgroundImage, BackgroundPosition, BackgroundRepeat, BackgroundSize, BorderPane}
import resourceGame.MainApp
import resourceGame.model.{Animal, AnimalPlot, Bean, BuildingPlot, Chicken, ComboBoxItem, ContainerPlot, Cow, Crop, CurrentGameData, EmptyItem, FarmPlot, Lettuce, NormalNewGameData, Plot, Score, Tomato, Turnip, Wheat}
import resourceGame.util.DialogBoxControl
import scalafx.Includes.*
import scalafx.beans.property.ObjectProperty
import scalafx.collections.ObservableBuffer
import scalafx.scene.control.Alert
import scalafx.scene.image.Image

@FXML
class GameSceneController():

  // fx:id labels
  // current resource labels variables
  @FXML var currentMoneyLabel: Label = _ //label number 1
  @FXML private var currentWaterLabel: Label = _ //label number 2
  @FXML var currentFodderLabel: Label = _ //label number 3
  @FXML private var currentSeasonLabel: Label = _ //label number 4
  @FXML private var nextSeasonLabel: Label = _ //label number 5

  // change resource labels variables
  @FXML private var changeMoneyLabel: Label = _ //change label number 1
  @FXML private var changeWaterLabel: Label = _ //change label number 2
  @FXML private var changeFodderLabel: Label = _ //change label number 3

  // quota labels
  @FXML private var quotaChangingLabel: Label = _
  @FXML private var quotaLabel: Label = _

  // imageView variables
  @FXML private var farmHouseImageView : ImageView = _ //plot id 1
  @FXML private var waterTankImageView : ImageView = _ //plot id 2
  @FXML private var barnHouseImageView : ImageView = _ //plot id 3
  @FXML private var farmPlot1ImageView : ImageView = _ //plot id 4
  @FXML private var farmPlot2ImageView : ImageView = _ //plot id 5
  @FXML private var farmPlot3ImageView : ImageView = _ //plot id 6
  @FXML private var farmPlot4ImageView : ImageView = _ //plot id 7
  @FXML private var farmPlot5ImageView : ImageView = _ //plot id 8
  @FXML private var farmPlot6ImageView : ImageView = _ //plot id 9
  @FXML private var animalPen1ImageView : ImageView = _ //plot id 10
  @FXML private var animalPen2ImageView : ImageView = _ //plot id 11

  // comboBox variables
  @FXML private var farmPlot1ComboBox: ComboBox[ComboBoxItem] = _ //plot id 4
  @FXML private var farmPlot2ComboBox: ComboBox[ComboBoxItem] = _ //plot id 5
  @FXML private var farmPlot3ComboBox: ComboBox[ComboBoxItem] = _ //plot id 6
  @FXML private var farmPlot4ComboBox: ComboBox[ComboBoxItem] = _ //plot id 7
  @FXML private var farmPlot5ComboBox: ComboBox[ComboBoxItem] = _ //plot id 8
  @FXML private var farmPlot6ComboBox: ComboBox[ComboBoxItem] = _ //plot id 9
  @FXML private var animalPen1ComboBox: ComboBox[ComboBoxItem] = _ //plot id 10
  @FXML private var animalPen2ComboBox: ComboBox[ComboBoxItem] = _ //plot id 11

  @FXML
  def handleClickFarm(): Unit = {
    handleClickPlot(1)
  }
  @FXML
  def handleClickWater(): Unit = {
    handleClickPlot(2)
  }
  @FXML
  def handleClickBarn(): Unit = {
    handleClickPlot(3)
  }
  @FXML
  def handleClickFarmPlot1(): Unit = {
    handleClickPlot(4)
  }
  @FXML
  def handleClickFarmPlot2(): Unit = {
    handleClickPlot(5)
  }
  @FXML
  def handleClickFarmPlot3(): Unit = {
    handleClickPlot(6)
  }
  @FXML
  def handleClickFarmPlot4(): Unit = {
    handleClickPlot(7)
  }
  @FXML
  def handleClickFarmPlot5(): Unit = {
    handleClickPlot(8)
  }
  @FXML
  def handleClickFarmPlot6(): Unit = {
    handleClickPlot(9)
  }
  @FXML
  def handleClickAnimalPen1(): Unit = {
    handleClickPlot(10)
  }
  @FXML
  def handleClickAnimalPen2(): Unit = {
    handleClickPlot(11)
  }

  @FXML
  def handleMarket(): Unit = {
    // show market window
    MainApp.showMarket(currentGameData.currentCrops, currentGameData.currentAnimalProduce, currentGameData.season.get())
  }

  @FXML
  def handleConvert(): Unit = {
    // show market window
    MainApp.showConvert(currentGameData.currentCrops)
  }

  @FXML
  def handleEndGame(): Unit = {
    // end game
    if DialogBoxControl.confirmExitQuitGame(1) then {
      MainApp.showResult(score,gameMode)
    }
  }

  @FXML
  def handleNextSeason(): Unit = {

    if (isEnoughResourceSeason(currentMoneyLabel.getText.toInt, changeMoneyLabel.getText.toInt + -currentGameData.currentQuota)
      && isEnoughResourceSeason(currentWaterLabel.getText.toInt, changeWaterLabel.getText.toInt)
      && isEnoughResourceSeason(currentFodderLabel.getText.toInt, changeFodderLabel.getText.toInt))
    then {
      if dialogBoxControl.confirmNextSeason(1) then { // Proceed to next season

        updateGameDataResources() // update all relevant data for next season
        MainApp.showSeasonSummary(score)

//        print statements for error checking
//        print(score.toString)
//        print(currentGameData.currentCrops.toString() + "\n")
//        print(currentGameData.currentAnimals.toString() + "\n")
//        print(currentGameData.currentAnimalProduce.toString() + "\n")
//        print(currentGameData.trackCurrentCrops + "\n")
//        print(currentGameData.trackCurrentAnimals + "\n")
//        print(currentGameData.money.getValue + "\n")
      }
    } else {
      if dialogBoxControl.confirmNextSeason(2) then {
        MainApp.showResult(score, gameMode)
      }
    }
  }

  // Initial resources
  val newGameData: NormalNewGameData.type = NormalNewGameData
  val currentGameData: CurrentGameData.type = CurrentGameData
  var score = new Score 

  // Game Mode variable
  var gameMode: Int = _

  // Game root scene layout reference for dynamic BG changing
  var rootBorderPane: Option[BorderPane] = None

  // Return values from Market and Convert interactions
  var marketMoneyReturnVal: Int = 0
  var marketItemsSoldReturnVal: Int = 0
  var convertFodderReturnVal: Int = 0
  var convertItemsConvertedReturnVal: Int = 0

  // Reusable resources
  private val constructionImage = new Image("/resourceGame/images/Construction_Site.png") // Initial construction site image
  val dialogBoxControl: DialogBoxControl.type = DialogBoxControl // initialize dialog control

  // Observable buffers with crops and animals for comboBox assignment
  private val crops = ObservableBuffer(EmptyItem(), Wheat(), Lettuce(), Turnip(), Tomato(), Bean())
  private val animals = ObservableBuffer(EmptyItem(), Chicken(), Cow())

  def initializeGameResources(): Unit = {
    // store current game data
    currentGameData.copyData(newGameData)
    score.currentGameData = currentGameData

    // startup scores in case player leaves early
    score.obtainGameDataScores()
    score.obtainSeasonalScore()
    currentGameData.finalScore = ObjectProperty[Int](score.totalScore)

    // prepare game mode
    if gameMode == 1 then { // free play
      quotaLabel.visible = false
      quotaChangingLabel.visible = false
    } else if gameMode == 2 then { // quota
      // initialize quota label
      quotaChangingLabel.text <== ObjectProperty[Int](currentGameData.currentQuota).delegate.asString
    }

    // initialize current resource labels
    currentMoneyLabel.text <== currentGameData.money.delegate.asString
    currentWaterLabel.text <== currentGameData.water.delegate.asString
    currentFodderLabel.text <== currentGameData.fodder.delegate.asString
    currentSeasonLabel.text <== currentGameData.season.delegate
    nextSeasonLabel.text <== currentGameData.getSeason(currentGameData.seasonCount + 1)

    // initialize change resource labels
    changeMoneyLabel.text <== 0.asString
    changeWaterLabel.text <== 0.asString
    changeFodderLabel.text <== 0.asString

    // initialize plots
    currentGameData.plotData = List(
      new BuildingPlot(1, farmHouseImageView, false, 100),
      new BuildingPlot(2, waterTankImageView, false, 100),
      new BuildingPlot(3, barnHouseImageView, false, 100),
      new FarmPlot(4, farmPlot1ImageView, false, 100, farmPlot1ComboBox, EmptyItem()),
      new FarmPlot(5, farmPlot2ImageView, false, 100, farmPlot2ComboBox, EmptyItem()),
      new FarmPlot(6, farmPlot3ImageView, false, 100, farmPlot3ComboBox, EmptyItem()),
      new FarmPlot(7, farmPlot4ImageView, false, 100, farmPlot4ComboBox, EmptyItem()),
      new FarmPlot(8, farmPlot5ImageView, false, 100, farmPlot5ComboBox, EmptyItem()),
      new FarmPlot(9, farmPlot6ImageView, false, 100, farmPlot6ComboBox, EmptyItem()),
      new AnimalPlot(10, animalPen1ImageView, false, 100, animalPen1ComboBox, EmptyItem()),
      new AnimalPlot(11, animalPen2ImageView, false, 100, animalPen2ComboBox, EmptyItem())
    )

    // initialize images to construction plots
    currentGameData.plotData.foreach(_.imageView.image = constructionImage)
  }

  // checks if resource goes below zero
  private def checkValueAboveZero(amount: Int): Boolean = {
    var isValid = false
    if amount >= 0 then
      isValid = true
    isValid
  }

  // update change display values
  private def updateChangeLabel(labelNumber: Int, changeValue: Int): Unit = {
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

  // specialized function to check if enough resource to finish season
  private def isEnoughResourceSeason(currentValue: Int, changeValue: Int): Boolean = {
    val totalChangeValue: Int = currentValue + changeValue
    if checkValueAboveZero(totalChangeValue) then
      true
    else {
      false
    }
  }

  // check if enough resource satisfies the action
  private def isEnoughResource(currentValue: Int, changeValue: Int, label: Label): Boolean = {
    val totalChangeValue: Int = label.getText.toInt + changeValue
    val updatedValue: Int = currentValue + totalChangeValue
    if checkValueAboveZero(updatedValue) then
      true
    else {
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(MainApp.stage)
        title = "Insufficient Resource"
        headerText = "You do not have enough resources to perform this action."
      alert.showAndWait()
      false
    }
  }

  // update resource display values
  def updateResourceLabel(label: Label, changeCost: Int): Unit = {
    val currentValue: Int = label.getText.toInt
    val updatedValue: Int = currentValue + changeCost
    val updatedValueProperty = ObjectProperty[Int](updatedValue)
    label.text <== updatedValueProperty.delegate.asString
  }

  // define what happens when imageView of plots are clicked
  private def handleClickPlot(plotId: Int): Unit = {
    for (plot <- currentGameData.plotData) {
      if (plot.id == plotId) then {
        if checkDevelop(plotId) then {
          if dialogBoxControl.confirmPlotAction(plot, plot.unlockCost) then
            val isSuccessful = isEnoughResource(currentMoneyLabel.getText.toInt, -plot.unlockCost, changeMoneyLabel)
            if isSuccessful then {
              updateChangeLabel(1, -plot.unlockCost)
              plot.isDeveloped = true
              plot match {
                case containerPlot: ContainerPlot =>
                  containerPlot.comboBox.visible = true
                  containerPlot.imageView.onMouseClicked = null

                  containerPlot match {
                    case farmPlot: FarmPlot =>
                      containerPlot.imageView.image = new Image("/resourceGame/images/Farm_Plot_Empty.png")
                      containerPlot.comboBox.items = crops
                      containerPlot.comboBox.value = EmptyItem()
                    case animalPlot: AnimalPlot =>
                      containerPlot.imageView.image = new Image("/resourceGame/images/Animal_Pen_Empty.png")
                      containerPlot.comboBox.items = animals
                      containerPlot.comboBox.value = EmptyItem()
                  }
                  containerPlot.comboBox.onAction = _ => {handleComboSelect(containerPlot.comboBox, containerPlot)}

                case buildingPlot: BuildingPlot =>
                  if buildingPlot.id == 1 then {
                    buildingPlot.imageView.image = new Image("/resourceGame/images/Farm_House.png")
                    buildingPlot.imageView.onMouseClicked = null
                  }
                  else if buildingPlot.id == 2 then {
                    updateChangeLabel(2, seasonalWaterIncome())

                    buildingPlot.imageView.image = new Image("/resourceGame/images/Water_Tank.png")
                    buildingPlot.imageView.onMouseClicked = null
                  }
                  else if buildingPlot.id == 3 then {
                    buildingPlot.imageView.image = new Image("/resourceGame/images/Barn_House.png")
                    buildingPlot.imageView.onMouseClicked = null
                  }
              }
            }
        }
      }
    }
  }

  private def seasonalWaterIncome(): Int = {
    val waterTankPlot = currentGameData.plotData(1) // water tank plot ID
     if waterTankPlot.isDeveloped then {
       currentGameData.seasonalWater
     } else {
       0
     }
  }

  // update development status, and check for prerequisite buildings
  private def checkDevelop(plotId: Int): Boolean = {
    // plotId: 1: Farm House, 2: Water Tank, 3: Barn House, 4-9: Farm Plot, 10-11: Animal Pen
    // in list, decrement by 1
    var isUnlockable = false
    if plotId == 1 then {
      isUnlockable = true
    }
    else if plotId == 2 then {
      if currentGameData.plotData(0).isDeveloped then {
        isUnlockable = true
      } else {
        dialogBoxControl.prerequisite(1)
      }
    }
    else if plotId == 3 then {
      if currentGameData.plotData(1).isDeveloped then {
        isUnlockable = true
      } else {
        dialogBoxControl.prerequisite(2)
      }
    }
    else if (3 < plotId && plotId < 10) then {
      if currentGameData.plotData(0).isDeveloped then {
        if currentGameData.plotData(1).isDeveloped then {
          isUnlockable = true
        } else{
          dialogBoxControl.prerequisite(2)
        }
      }else {
        dialogBoxControl.prerequisite(1)
      }
    }
    else if plotId > 9 then {
      if currentGameData.plotData(2).isDeveloped then {
        isUnlockable = true
      } else {
        dialogBoxControl.prerequisite(3)
      }
    }
    isUnlockable
  }

  // handle selection of comboBox items with dynamic update to labels
  private def handleComboSelect(comboBox: ComboBox[ComboBoxItem], currentPlot: ContainerPlot): Unit = {

    val currentItem = comboBox.value.value
    val previousItem = currentPlot.currentContain

    currentPlot match {
      case farmPlot: FarmPlot =>
        itemCostHandler(currentItem, previousItem, farmPlot)

      case animalPlot: AnimalPlot =>
        itemCostHandler(currentItem, previousItem, animalPlot)
    }
  }

  // match the abstract class to concrete class
  private def itemCostHandler(currentItem: ComboBoxItem, previousItem: ComboBoxItem, currentPlot: ContainerPlot): Unit = {
    // match type 1: Crops, match type 2: Animals
    var moneyCostDifference = previousItem.firstCost - currentItem.firstCost
    var waterCostDifference, fodderCostDifference = 0

    currentPlot.currentContain = currentItem

    currentPlot match {
      case farmPlot: FarmPlot => // crop costs
        previousItem match {
          case fromEmptyItem: EmptyItem =>
            waterCostDifference = fromEmptyItem.firstCost - currentItem.asInstanceOf[Crop].waterCost
          case fromCropItem: Crop =>
            currentItem match {
              case currentEmptyItem: EmptyItem =>
                waterCostDifference = fromCropItem.waterCost - currentEmptyItem.firstCost
              case currentCropItem: Crop =>
                waterCostDifference = fromCropItem.waterCost - currentCropItem.waterCost
            }
        }
        if isEnoughResource(currentMoneyLabel.getText.toInt, moneyCostDifference, changeMoneyLabel) &&
          isEnoughResource(currentWaterLabel.getText.toInt, waterCostDifference, changeWaterLabel)
        then {
          setPlotImage(currentPlot, currentItem)
          updateChangeLabel(1, moneyCostDifference)
          updateChangeLabel(2, waterCostDifference)
        } else {
          resetAction(currentPlot, previousItem)
        }

      case animalPlot: AnimalPlot => // animal costs
        previousItem match {
          case fromEmptyItem: EmptyItem =>
            currentGameData.trackCurrentAnimals.get(currentPlot.id) match {
              case Some(seasonStoredAnimal) =>
                if seasonStoredAnimal == currentItem.asInstanceOf[Animal] then {
                  moneyCostDifference = -seasonStoredAnimal.sellValue
                  waterCostDifference = -seasonStoredAnimal.waterCost
                  fodderCostDifference = -seasonStoredAnimal.fodderCost
                } else {
                  waterCostDifference = fromEmptyItem.firstCost - currentItem.asInstanceOf[Animal].waterCost
                  fodderCostDifference = fromEmptyItem.firstCost - currentItem.asInstanceOf[Animal].fodderCost
                }
              case None =>
                waterCostDifference = fromEmptyItem.firstCost - currentItem.asInstanceOf[Animal].waterCost
                fodderCostDifference = fromEmptyItem.firstCost - currentItem.asInstanceOf[Animal].fodderCost
            }
          case fromAnimalItem: Animal =>
            currentItem match {
              case currentEmptyItem: EmptyItem =>
                currentGameData.trackCurrentAnimals.get(currentPlot.id) match {
                  case Some(seasonStoredAnimal) =>
                    if seasonStoredAnimal == fromAnimalItem then {
                      moneyCostDifference = seasonStoredAnimal.sellValue
                      waterCostDifference = fromAnimalItem.waterCost - currentEmptyItem.firstCost
                      fodderCostDifference = fromAnimalItem.fodderCost - currentEmptyItem.firstCost
                    } else {
                      waterCostDifference = fromAnimalItem.waterCost - currentEmptyItem.firstCost
                      fodderCostDifference = fromAnimalItem.fodderCost - currentEmptyItem.firstCost
                    }
                  case None =>
                    waterCostDifference = fromAnimalItem.waterCost - currentEmptyItem.firstCost
                    fodderCostDifference = fromAnimalItem.fodderCost - currentEmptyItem.firstCost
                }
              case currentAnimalItem: Animal =>
                currentGameData.trackCurrentAnimals.get(currentPlot.id) match {
                  case Some(seasonStoredAnimal) =>
                    if seasonStoredAnimal == fromAnimalItem then {
                      moneyCostDifference = seasonStoredAnimal.sellValue - currentAnimalItem.firstCost
                      waterCostDifference = seasonStoredAnimal.waterCost - currentAnimalItem.waterCost
                      fodderCostDifference = seasonStoredAnimal.fodderCost - currentAnimalItem.fodderCost
                    }
                    else if seasonStoredAnimal == currentAnimalItem then {
                      moneyCostDifference = fromAnimalItem.firstCost - seasonStoredAnimal.sellValue
                      waterCostDifference = fromAnimalItem.waterCost - seasonStoredAnimal.waterCost
                      fodderCostDifference = fromAnimalItem.fodderCost - seasonStoredAnimal.fodderCost
                    } else {
                      waterCostDifference = fromAnimalItem.waterCost - currentAnimalItem.waterCost
                      fodderCostDifference = fromAnimalItem.fodderCost - currentAnimalItem.fodderCost
                    }
                  case None =>
                    waterCostDifference = fromAnimalItem.waterCost - currentAnimalItem.waterCost
                    fodderCostDifference = fromAnimalItem.fodderCost - currentAnimalItem.fodderCost
                }


            }
        }
        if isEnoughResource(currentMoneyLabel.getText.toInt, moneyCostDifference, changeMoneyLabel) &&
          isEnoughResource(currentWaterLabel.getText.toInt, waterCostDifference, changeWaterLabel) &&
          isEnoughResource(currentFodderLabel.getText.toInt, fodderCostDifference, changeFodderLabel) then {
          setPlotImage(currentPlot, currentItem)
          updateChangeLabel(1, moneyCostDifference)
          updateChangeLabel(2, waterCostDifference)
          updateChangeLabel(3, fodderCostDifference)
        } else {
          resetAction(currentPlot, previousItem)
        }

      }
  }

  // reset comboBox selection due to insufficient resource
  private def resetAction(currentPlot: ContainerPlot, previousItem: ComboBoxItem): Unit = {
    currentPlot.comboBox.onAction = null
    currentPlot.currentContain = previousItem
    currentPlot.comboBox.value.setValue(previousItem)
    currentPlot.comboBox.onAction = _ => {
      handleComboSelect(currentPlot.comboBox, currentPlot)
    }
  }

  // update plot image based on current plot item
  private def setPlotImage(plot: Plot, comboBoxItem: ComboBoxItem): Unit = {
    comboBoxItem match {
      case wheat: Wheat => plot.imageView.image = Image("/resourceGame/images/Farm_Plot_Wheat.png")
      case lettuce: Lettuce => plot.imageView.image = Image("/resourceGame/images/Farm_Plot_Lettuce.png")
      case turnip: Turnip => plot.imageView.image = Image("/resourceGame/images/Farm_Plot_Turnip.png")
      case tomato: Tomato => plot.imageView.image = Image("/resourceGame/images/Farm_Plot_Tomato.png")
      case bean: Bean => plot.imageView.image = Image("/resourceGame/images/Farm_Plot_Bean.png")
      case chicken: Chicken => plot.imageView.image = Image("/resourceGame/images/Animal_Pen_Chicken.png")
      case cow: Cow => plot.imageView.image = Image("/resourceGame/images/Animal_Pen_Cow.png")

      case emptyItem: EmptyItem =>
        plot match
          case animalPlot: AnimalPlot =>
            animalPlot.imageView.image = Image("/resourceGame/images/Animal_Pen_Empty.png")
          case farmPlot: FarmPlot =>
            farmPlot.imageView.image = Image("/resourceGame/images/Farm_Plot_Empty.png")
    }
  }

  // save resources from each season
  private def updateGameDataResources(): Unit = {

    // reset farm plots for the new season, and save them to "inventory" in currentGameData.currentCrops
    handleComboBoxDataPerSeason()

    // calculate number of plots developed this season
    var numberPlotsDeveloped = 0
    currentGameData.plotData.foreach( plot =>
      if (plot.isDeveloped) then {
        numberPlotsDeveloped += 1
      }
    )
    currentGameData.totalPlotsDeveloped = numberPlotsDeveloped

    // tracks number of item sold and converted in market and convert
    currentGameData.itemsSold += marketItemsSoldReturnVal
    currentGameData.itemsConverted += convertItemsConvertedReturnVal

    // update current resource labels with change label values
    if gameMode == 1 then {
      updateResourceLabel(currentMoneyLabel, changeMoneyLabel.getText.toInt)
    } else if gameMode == 2 then {
      updateResourceLabel(currentMoneyLabel, changeMoneyLabel.getText.toInt + -currentGameData.currentQuota)
    }
    updateResourceLabel(currentWaterLabel, changeWaterLabel.getText.toInt)
    updateResourceLabel(currentFodderLabel, changeFodderLabel.getText.toInt)

    // then update the labels to defaults, while storing the current values
    currentGameData.money = ObjectProperty[Int](currentMoneyLabel.getText.toInt)
    currentGameData.water = ObjectProperty[Int](currentWaterLabel.getText.toInt)
    currentGameData.fodder = ObjectProperty[Int](currentFodderLabel.getText.toInt)

    // update quota label in normal game mode
    if gameMode == 2 then{
      currentGameData.currentQuota += currentGameData.quotaIncrement
      quotaChangingLabel.text <== ObjectProperty[Int](currentGameData.currentQuota).delegate.asString()
    }

    changeMoneyLabel.text <== 0.asString
    val cropWaterChange: Int = currentGameData.trackCurrentCrops.values.map(_.waterCost).sum
    changeWaterLabel.text <== (changeWaterLabel.getText.toInt + cropWaterChange).asString()
//    changeFodderLabel.text <== 0.asString

    // handle season information labels
    currentGameData.nextSeason()
    currentSeasonLabel.text <== currentGameData.season.delegate
    nextSeasonLabel.text <== currentGameData.getSeason(currentGameData.seasonCount + 1)

    handleBackgroundSeasons() // update bg image based on season

    // tabulate seasonal scores, and add to total score
    score.obtainGameDataScores()
    score.obtainSeasonalScore()
    currentGameData.finalScore = ObjectProperty[Int](score.totalScore)
  }

  // reset farm plots to empty, store crops in currentGameData.currentCrops
  // store animal data and animal produce data from combo boxes to currentGameData.currentAnimals & currentGameData.currentProduce
  private def handleComboBoxDataPerSeason(): Unit = {

    currentGameData.currentAnimals.clear() // clear the previous season's animals
    currentGameData.trackCurrentAnimals.clear() // clear the previous season's animal maps
    currentGameData.trackCurrentCrops.clear() // clear the previous season's crop maps

    for (plot <- currentGameData.plotData) {
      plot match {

        case containerPlot: ContainerPlot =>
          containerPlot match {

            case farmPlot: FarmPlot =>
              val comboBoxItem = farmPlot.comboBox.value.value
              comboBoxItem match {
                case crop: Crop =>
                  currentGameData.currentCrops += crop
                  currentGameData.totalCropsHarvested += 1
                  currentGameData.trackCurrentCrops += farmPlot.id -> crop
                case _ =>
                  None
              }
              farmPlot.comboBox.onAction = null
              farmPlot.currentContain = EmptyItem() // reset to Empty
              farmPlot.comboBox.value.setValue(EmptyItem()) // reset to Empty
              if farmPlot.isDeveloped then {
                farmPlot.imageView.image = Image("/resourceGame/images/Farm_Plot_Empty.png") // reset to empty plot image
              }
              containerPlot.comboBox.onAction = _ => {handleComboSelect(containerPlot.comboBox, containerPlot)}

            case animalPlot: AnimalPlot =>
              val comboBoxItem = animalPlot.comboBox.value.value
              comboBoxItem match {
                case animal: Animal =>
                  currentGameData.currentAnimals += animal
                  currentGameData.totalAnimalsMaintainedPerSeason += 1
                  currentGameData.trackCurrentAnimals += animalPlot.id -> animal
                  currentGameData.currentAnimalProduce += animal.produce
                  currentGameData.totalAnimalProduceMade += 1
                case _ =>
                  None
              }

            case _ =>
              None
          }
        case _ =>
          None
      }
    }
  }

  // dynamic changing of seasons background
  private def handleBackgroundSeasons(): Unit = {
    var bgImage: Image = null
    currentGameData.season.value match {
      case "Summer" =>
        bgImage = new Image("/resourceGame/images/Scenery_Smaller_Summer.png")
      case "Autumn" =>
        bgImage = new Image("/resourceGame/images/Scenery_Smaller_Autumn.png")
      case "Winter" =>
        bgImage = new Image("/resourceGame/images/Scenery_Smaller_Winter.png")
      case "Spring" =>
        bgImage = new Image("/resourceGame/images/Scenery_Smaller_Spring.png")
    }
    val newBackground = new Background(
      new BackgroundImage(
        bgImage,
        BackgroundRepeat.NO_REPEAT,
        BackgroundRepeat.NO_REPEAT,
        BackgroundPosition.CENTER,
        new BackgroundSize(100, 100, true, true, true, true)
      )
    )
    rootBorderPane.foreach(_.background = newBackground)
  }




