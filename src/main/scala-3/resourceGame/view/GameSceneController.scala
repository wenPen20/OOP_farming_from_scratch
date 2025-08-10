package resourceGame.view

import javafx.event.ActionEvent
import javafx.fxml.FXML
import javafx.scene.control.{ComboBox, Label}
import javafx.scene.image.ImageView
import resourceGame.MainApp
import scalafx.Includes.*
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.scene.image.Image
import scalafx.scene.input.MouseEvent

@FXML
class GameSceneController():

  // fx:id labels
  // current resource labels variables
  @FXML var currentMoneyLabel: Label = _
  @FXML var currentWaterLabel: Label = _
  @FXML var currentFodderLabel: Label = _
  @FXML var currentSeasonLabel: Label = _

  // change resource labels variables
  @FXML var changeMoneyLabel: Label = _
  @FXML var changeWaterLabel: Label = _
  @FXML var changeFodderLabel: Label = _

  // imageView variables
  @FXML var farmImageView : ImageView = _
  @FXML var waterImageView : ImageView = _
  @FXML var barnImageView : ImageView = _
  @FXML var farmPlot1ImageView : ImageView = _
  @FXML var farmPlot2ImageView : ImageView = _
  @FXML var farmPlot3ImageView : ImageView = _
  @FXML var farmPlot4ImageView : ImageView = _
  @FXML var farmPlot5ImageView : ImageView = _
  @FXML var farmPlot6ImageView : ImageView = _
  @FXML var animalPen1ImageView : ImageView = _
  @FXML var animalPen2ImageView : ImageView = _

  // comboBox variables
  @FXML var farmPlot1ComboBox: ComboBox[String] = _
  @FXML var farmPlot2ComboBox: ComboBox[String] = _
  @FXML var farmPlot3ComboBox: ComboBox[String] = _
  @FXML var farmPlot4ComboBox: ComboBox[String] = _
  @FXML var farmPlot5ComboBox: ComboBox[String] = _
  @FXML var farmPlot6ComboBox: ComboBox[String] = _
  @FXML var animalPen1ComboBox: ComboBox[String] = _
  @FXML var animalPen2ComboBox: ComboBox[String] = _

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


    // set them in a list
    val imageViewList = List(farmImageView, waterImageView, barnImageView,
      farmPlot1ImageView, farmPlot2ImageView, farmPlot3ImageView, farmPlot4ImageView,
      farmPlot5ImageView, farmPlot6ImageView, animalPen1ImageView, animalPen2ImageView)

    // initialize images for all construction plots
    imageViewList.foreach(_.image = constructionImage)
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

  @FXML
  def handleClickFarm(): Unit = {
    unlock(1)
    farmImageView.image = new Image("resourceGame/images/Farm_House.png")
    farmImageView.onMouseClicked = (e:MouseEvent) => {
      print("To be Implemented")
    }
  }
  @FXML
  def handleClickWater(): Unit = {
    unlock(2)
    waterImageView.image = new Image("resourceGame/images/Water_Tank.png")
    waterImageView.onMouseClicked = (e: MouseEvent) => {
      print("To be Implemented")
    }
  }
  @FXML
  def handleClickBarn(): Unit = {
    unlock(3)
    barnImageView.image = new Image("resourceGame/images/Barn_House.png")
    barnImageView.onMouseClicked = (e: MouseEvent) => {
      print("To be Implemented")
    }
  }
  @FXML
  def handleClickFarmPlot1(): Unit = {
    unlock(4)
    farmPlot1ComboBox.visible = true
  }
  @FXML
  def handleClickFarmPlot2(): Unit = {
    unlock(5)
    farmPlot2ComboBox.visible = true
  }
  @FXML
  def handleClickFarmPlot3(): Unit = {
    unlock(6)
    farmPlot3ComboBox.visible = true
  }
  @FXML
  def handleClickFarmPlot4(): Unit = {
    unlock(7)
    farmPlot4ComboBox.visible = true
  }
  @FXML
  def handleClickFarmPlot5(): Unit = {
    unlock(8)
    farmPlot5ComboBox.visible = true
  }
  @FXML
  def handleClickFarmPlot6(): Unit = {
    unlock(9)
    farmPlot6ComboBox.visible = true
  }
  @FXML
  def handleClickAnimalPen1(): Unit = {
    unlock(10)
    animalPen1ComboBox.visible = true
  }
  @FXML
  def handleClickAnimalPen2(): Unit = {
    unlock(11)
    animalPen2ComboBox.visible = true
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

  // update change label
  def spendResource(labelNumber: Int, label: Label, cost: Int): Unit = {
    val currentValue: Int = label.getText.toInt
    val updatedValue: Int = currentValue - cost
    if checkCurrentResource(updatedValue) then
      val updatedValueProperty = ObjectProperty[Int](updatedValue)
      label.text <== updatedValueProperty.delegate.asString
      updateChangeLabel(labelNumber, updatedValue - currentValue)
  }

  // disable unlock function, and enable farmPlot, animalPen functions
  def handleUnlock(): Unit = {

  }

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???

  @FXML
  def handleGoal(): Unit = {

  }

  @FXML
  def handleNextSeason(): Unit = {

  }

  @FXML
  def handleForecast(): Unit = {

  }


