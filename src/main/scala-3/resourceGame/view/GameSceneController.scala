package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{ComboBox, Label}
import javafx.scene.image.ImageView
import resourceGame.MainApp
import resourceGame.model.{Animal, ContainerPlot, BuildingPlot, Crop, Plot}
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}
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
  @FXML var farmPlot1ComboBox: ComboBox[String] = _ //plot id 4
  @FXML var farmPlot2ComboBox: ComboBox[String] = _ //plot id 5
  @FXML var farmPlot3ComboBox: ComboBox[String] = _ //plot id 6
  @FXML var farmPlot4ComboBox: ComboBox[String] = _ //plot id 7
  @FXML var farmPlot5ComboBox: ComboBox[String] = _ //plot id 8
  @FXML var farmPlot6ComboBox: ComboBox[String] = _ //plot id 9
  @FXML var animalPen1ComboBox: ComboBox[String] = _ //plot id 10
  @FXML var animalPen2ComboBox: ComboBox[String] = _ //plot id 11

  @FXML
  def handleClickFarm(): Unit = {
    unlock(1)
    farmImageView.image = new Image("resourceGame/images/Farm_House.png")
    farmImageView.onMouseClicked = (e: MouseEvent) => {
      print("To be Implemented") // SHOW MODAL
    }
  }

  @FXML
  def handleClickWater(): Unit = {
    unlock(2)
    waterImageView.image = new Image("resourceGame/images/Water_Tank.png")
    waterImageView.onMouseClicked = (e: MouseEvent) => {
      print("To be Implemented") // SHOW MODAL
    }
  }

  @FXML
  def handleClickBarn(): Unit = {
    unlock(3)
    barnImageView.image = new Image("resourceGame/images/Barn_House.png")
    barnImageView.onMouseClicked = (e: MouseEvent) => {
      print("To be Implemented") // SHOW MODAL
    }
  }

  @FXML
  def handleClickFarmPlot1(): Unit = {
    unlock(4)
  }
  @FXML
  def handleClickFarmPlot2(): Unit = {
    unlock(5)
  }
  @FXML
  def handleClickFarmPlot3(): Unit = {
    unlock(6)
  }
  @FXML
  def handleClickFarmPlot4(): Unit = {
    unlock(7)
  }
  @FXML
  def handleClickFarmPlot5(): Unit = {
    unlock(8)
  }
  @FXML
  def handleClickFarmPlot6(): Unit = {
    unlock(9)
  }
  @FXML
  def handleClickAnimalPen1(): Unit = {
    unlock(10)
  }
  @FXML
  def handleClickAnimalPen2(): Unit = {
    unlock(11)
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

  // Initial construction site image
  val constructionImage = new Image("resourceGame/images/Construction_Site.png")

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
    val plots: List[Plot] = List(
      new BuildingPlot(1, farmImageView, false),
      new BuildingPlot(2, waterImageView, false),
      new BuildingPlot(3, barnImageView, false),
      new ContainerPlot(4, farmPlot1ImageView, false, farmPlot1ComboBox, false),
      new ContainerPlot(5, farmPlot2ImageView, false, farmPlot2ComboBox, false),
      new ContainerPlot(6, farmPlot3ImageView, false, farmPlot3ComboBox, false),
      new ContainerPlot(7, farmPlot4ImageView, false, farmPlot4ComboBox, false),
      new ContainerPlot(8, farmPlot5ImageView, false, farmPlot5ComboBox, false),
      new ContainerPlot(9, farmPlot6ImageView, false, farmPlot6ComboBox, false),
      new ContainerPlot(10, animalPen1ImageView, false, animalPen1ComboBox, false),
      new ContainerPlot(11, animalPen2ImageView, false, animalPen2ComboBox, false)
    )

    // initialize images for all construction plots
    plots.foreach(_.imageView.image = constructionImage)
  }

  def checkValueAboveZero(amount: Int): Boolean = {
    var isValid = false

    // checks if resource goes below zero
    if amount >= 0 then
      isValid = true

    isValid
  }


  // update change label
  def spendResource(labelNumber: Int, label: Label, cost: Int): Unit = {
    val currentValue: Int = label.getText.toInt
    val updatedValue: Int = currentValue - cost
    if checkValueAboveZero(updatedValue) then
      val updatedValueProperty = ObjectProperty[Int](updatedValue)
      label.text <== updatedValueProperty.delegate.asString
      updateChangeLabel(labelNumber, updatedValue - currentValue)
    else
      val alert = new Alert(Alert.AlertType.Error):
        initOwner(MainApp.stage)
        title = "Insufficient Resource"
        headerText = "You do not have enough resources to perform this action."
      alert.showAndWait()
  }

  def initializeComboBox(plotNumber: Int): Unit = {
    plotNumber match {
      case 4 =>
        farmPlot1ComboBox.visible = true
      case 5 =>
        farmPlot2ComboBox.visible = true
      case 6 =>
        farmPlot3ComboBox.visible = true
      case 7 =>
        farmPlot4ComboBox.visible = true
      case 8 =>
        farmPlot5ComboBox.visible = true
      case 9 =>
        farmPlot6ComboBox.visible = true
      case 10 =>
        animalPen1ComboBox.visible = true
      case 11 =>
        animalPen2ComboBox.visible = true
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

  def confirmAction(): Unit = {
    // Confirmation alert
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()
    result match {
      case Some(ButtonType.OK) =>
        alert.close()
      case Some(ButtonType.Cancel) =>
        alert.close()
    }
  }


  // handle unlocking the 11 unlocks
  def unlock(labelNumber: Int): Unit = {

    labelNumber match {
      case 1 =>
        spendResource(1, currentMoneyLabel, 100)
      case 2 =>
        spendResource(1, currentMoneyLabel, 100)
      case 3 =>
        spendResource(1, currentMoneyLabel, 100)
      case 4 =>
        spendResource(1, currentMoneyLabel, 100)
      case 5 =>
        spendResource(1, currentMoneyLabel, 100)
      case 6 =>
        spendResource(1, currentMoneyLabel, 100)
      case 7 =>
        spendResource(1, currentMoneyLabel, 100)
      case 8 =>
        spendResource(1, currentMoneyLabel, 100)
      case 9 =>
        spendResource(1, currentMoneyLabel, 100)
      case 10 =>
        spendResource(1, currentMoneyLabel, 100)
      case 11 =>
        spendResource(1, currentMoneyLabel, 100)
    }
  }

  // disable unlock function, and enable farmPlot, animalPen functions
  def handleUnlock(): Unit = {

  }

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???



