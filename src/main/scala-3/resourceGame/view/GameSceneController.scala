package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{ComboBox, Label}
import javafx.scene.image.ImageView
import resourceGame.MainApp
import resourceGame.model.{Animal, Bean, BuildingPlot, Chicken, ComboBoxItem, ContainerPlot, Cow, Crop, EmptyItem, Lettuce, Plot, Tomato, Turnip, Wheat}
import resourceGame.util.DialogBox
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.collections.ObservableBuffer
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.scene.image.Image
import scalafx.scene.input.MouseEvent

@FXML
class GameSceneController():

  // fx:id labels
  // current resource labels variables
  @FXML var currentMoneyLabel: Label = _ //label number 1
  @FXML var currentWaterLabel: Label = _ //label number 2
  @FXML var currentFodderLabel: Label = _ //label number 3
  @FXML var currentSeasonLabel: Label = _ //label number 4

  // change resource labels variables
  @FXML var changeMoneyLabel: Label = _ //change label number 1
  @FXML var changeWaterLabel: Label = _ //change label number 2
  @FXML var changeFodderLabel: Label = _ //change label number 3

  // imageView variables
  @FXML var farmImageView : ImageView = _ //plot id 1
  @FXML var waterImageView : ImageView = _ //plot id 2
  @FXML var barnImageView : ImageView = _ //plot id 3
  @FXML var farmPlot1ImageView : ImageView = _ //plot id 4
  @FXML var farmPlot2ImageView : ImageView = _ //plot id 5
  @FXML var farmPlot3ImageView : ImageView = _ //plot id 6
  @FXML var farmPlot4ImageView : ImageView = _ //plot id 7
  @FXML var farmPlot5ImageView : ImageView = _ //plot id 8
  @FXML var farmPlot6ImageView : ImageView = _ //plot id 9
  @FXML var animalPen1ImageView : ImageView = _ //plot id 10
  @FXML var animalPen2ImageView : ImageView = _ //plot id 11

  // comboBox variables
  @FXML var farmPlot1ComboBox: ComboBox[ComboBoxItem] = _ //plot id 4
  @FXML var farmPlot2ComboBox: ComboBox[ComboBoxItem] = _ //plot id 5
  @FXML var farmPlot3ComboBox: ComboBox[ComboBoxItem] = _ //plot id 6
  @FXML var farmPlot4ComboBox: ComboBox[ComboBoxItem] = _ //plot id 7
  @FXML var farmPlot5ComboBox: ComboBox[ComboBoxItem] = _ //plot id 8
  @FXML var farmPlot6ComboBox: ComboBox[ComboBoxItem] = _ //plot id 9
  @FXML var animalPen1ComboBox: ComboBox[ComboBoxItem] = _ //plot id 10
  @FXML var animalPen2ComboBox: ComboBox[ComboBoxItem] = _ //plot id 11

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
  def handleGoal(): Unit = {
    // SHOW MODAL
  }

  @FXML
  def handleNextSeason(): Unit = {

  }

  @FXML
  def handleForecast(): Unit = {
    // SHOW MODAL
  }

  // Initial resources
  var initMoney = ObjectProperty[Int](1000)
  var initWater = ObjectProperty[Int](100)
  var initFodder = ObjectProperty[Int](0)
  var initSeason = StringProperty("Summer")
  var score = ObjectProperty[Int](0)

  val constructionImage = new Image("resourceGame/images/Construction_Site.png") // Initial construction site image
  var plots: List[Plot] = null // initialize plot list
  val dialogBoxControl: DialogBox = new DialogBox() // initialize dialog control

  // Observable buffers with crops and animals for comboBox assignment
  val crops = ObservableBuffer(EmptyItem, Wheat(), Lettuce(), Turnip(), Tomato(), Bean())
  val animals = ObservableBuffer(EmptyItem, Chicken(), Cow())

  def initializeGameResources(): Unit = {
    // initialize current resource labels
    currentMoneyLabel.text <== initMoney.delegate.asString
    currentWaterLabel.text <== initWater.delegate.asString
    currentFodderLabel.text <== initFodder.delegate.asString
    currentSeasonLabel.text <== initSeason.delegate

    // initialize change resource labels
    changeMoneyLabel.text <== 0.asString
    changeWaterLabel.text <== 0.asString
    changeFodderLabel.text <== 0.asString

    // initialize plots
    plots = List(
      new BuildingPlot(1, farmImageView, false, 100),
      new BuildingPlot(2, waterImageView, false, 100),
      new BuildingPlot(3, barnImageView, false, 100),
      new ContainerPlot(4, farmPlot1ImageView, false, 100, "Farm Plot",farmPlot1ComboBox, false),
      new ContainerPlot(5, farmPlot2ImageView, false, 100, "Farm Plot",farmPlot2ComboBox, false),
      new ContainerPlot(6, farmPlot3ImageView, false, 100, "Farm Plot",farmPlot3ComboBox, false),
      new ContainerPlot(7, farmPlot4ImageView, false, 100, "Farm Plot",farmPlot4ComboBox, false),
      new ContainerPlot(8, farmPlot5ImageView, false, 100, "Farm Plot",farmPlot5ComboBox, false),
      new ContainerPlot(9, farmPlot6ImageView, false, 100, "Farm Plot",farmPlot6ComboBox, false),
      new ContainerPlot(10, animalPen1ImageView, false, 100, "Animal Pen",animalPen1ComboBox, false),
      new ContainerPlot(11, animalPen2ImageView, false, 100, "Animal Pen",animalPen2ComboBox, false)
    )

    // initialize images for all construction plots
    plots.foreach(_.imageView.image = constructionImage)
  }

  // checks if resource goes below zero
  def checkValueAboveZero(amount: Int): Boolean = {
    var isValid = false
    if amount >= 0 then
      isValid = true
    isValid
  }

  // update change label
  def spendResource(labelNumber: Int, label: Label, cost: Int): Boolean = {
    val currentValue: Int = label.getText.toInt
    val updatedValue: Int = currentValue - cost
    if checkValueAboveZero(updatedValue) then
      val updatedValueProperty = ObjectProperty[Int](updatedValue)
      label.text <== updatedValueProperty.delegate.asString
      updateChangeLabel(labelNumber, updatedValue - currentValue)
      true
    else
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(MainApp.stage)
        title = "Insufficient Resource"
        headerText = "You do not have enough resources to perform this action."
      alert.showAndWait()
      false
  }

  // define what happens when imageView of plots are clicked
  def handleClickPlot(plotId: Int): Unit = {
    for (plot <- plots) {
      if (plot.id == plotId) then {
        if !plot.isDeveloped then {
          if dialogBoxControl.confirmAction(1, plot.unlockCost) then
            val isSuccessful = spendResource(1, currentMoneyLabel, plot.unlockCost)
            if isSuccessful then
              plot.isDeveloped = true

              plot match {
                case containerPlot: ContainerPlot =>
                  containerPlot.comboBox.visible = true
                  containerPlot.imageView.onMouseClicked = null
                  if containerPlot.plotType == "Farm Plot" then {
                    containerPlot.imageView.image = new Image("resourceGame/images/Farm_Plot_Empty.png")
                    containerPlot.comboBox = populateComboBox(1)
                  } else {
                    containerPlot.imageView.image = new Image("resourceGame/images/Animal_Pen_Empty.png")
                  }

                case buildingPlot: BuildingPlot =>
                  if buildingPlot.id == 1 then {
                    buildingPlot.imageView.image = new Image("resourceGame/images/Farm_House.png")
                    buildingPlot.imageView.onMouseClicked = (e: MouseEvent) =>
                      print("To be Implemented") // SHOW MODAL
                  }
                  if buildingPlot.id == 2 then {
                    buildingPlot.imageView.image = new Image("resourceGame/images/Water_Tank.png")
                    buildingPlot.imageView.onMouseClicked = (e: MouseEvent) =>
                      print("To be Implemented") // SHOW MODAL
                  }
                  if buildingPlot.id == 3 then {
                    buildingPlot.imageView.image = new Image("resourceGame/images/Barn_House.png")
                    buildingPlot.imageView.onMouseClicked = (e: MouseEvent) =>
                      print("To be Implemented") // SHOW MODAL
                  }
              }
        }
      }
    }
  }

  // function to help populate combo boxes (drop down lists) modified from ChatGPT
  def populateComboBox(comboBoxType: Int): ComboBox[ComboBoxItem] = {
    comboBoxType match {
      case 1 =>
        val returnCombo = ComboBox[ComboBoxItem](crops)
        returnCombo.setCellFactory(_ => new javafx.scene.control.ListCell[ComboBoxItem](){
          override def updateItem(item: ComboBoxItem, empty: Boolean): Unit = {
            super.updateItem(item, empty)
            if (item != null) {
              setText(item.toString)
            }
          }
        })
        returnCombo
    }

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


  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???



