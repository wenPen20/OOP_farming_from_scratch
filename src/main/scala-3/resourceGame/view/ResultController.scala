package resourceGame.view

import javafx.animation.{KeyFrame, Timeline}
import javafx.fxml.FXML
import javafx.scene.control.{Button, Label}
import javafx.scene.image.ImageView
import javafx.util.Duration
import resourceGame.MainApp
import resourceGame.model.Score
import scalafx.Includes.*
import scalafx.beans.property.StringProperty
import scalafx.scene.image.Image
import scalafx.stage.Stage

@FXML
class ResultController():
  // MODEL PROPERTY

  @FXML private var star1: ImageView = _
  @FXML private var star2: ImageView = _
  @FXML private var star3: ImageView = _
  @FXML private var star4: ImageView = _
  @FXML private var star5: ImageView = _

  @FXML var suImage: ImageView = _

  @FXML private var returnToMainMenuButton: Button = _

  @FXML private var scoreDetailsLabel: Label = _
  @FXML private var totalScoreLabel: Label = _
  @FXML private var disclaimerLabel: Label = _

  @FXML
  def handleReturnToMainMenu(): Unit = {
    // return to Main Menu
    resultStage.foreach(_.close())
    if gameModeValue == 2 then {
      MainApp.currentPlayer.updatePlayerData(playerTotalScore)
    }
    MainApp.showMainMenu()
  }

  // initiate list for easier group access
  private lazy val starList: List[ImageView] = List(star1, star2, star3, star4, star5)

  // store variables for return
  private var playerTotalScore: Int = _
  var gameModeValue: Int = _

  // STAGE PROPERTY
  var resultStage: Option[Stage] = None

  // RETURN PROPERTY

  def initializeResult(score: Score): Unit = {

    // initialize score items
    score.calculateTotalScore()
    score.handleRating()
    totalScoreLabel.text <== StringProperty("").delegate
    playerTotalScore = score.totalScore

    if gameModeValue == 1 then {
      disclaimerLabel.visible = true
    }

    score.starRating match { // assign star images based on score rating
      case 1 =>
        val goldStars = starList.take(1)
        goldStars.foreach(_.image = Image("/resourceGame/images/Star_Gold.png"))
        val greyStars = starList.takeRight(4)
        greyStars.foreach(_.image = Image("/resourceGame/images/Star_Grey.png"))
      case 2 =>
        val goldStars = starList.take(2)
        goldStars.foreach(_.image = Image("/resourceGame/images/Star_Gold.png"))
        val greyStars = starList.takeRight(3)
        greyStars.foreach(_.image = Image("/resourceGame/images/Star_Grey.png"))
      case 3 =>
        val goldStars = starList.take(3)
        goldStars.foreach(_.image = Image("/resourceGame/images/Star_Gold.png"))
        val greyStars = starList.takeRight(2)
        greyStars.foreach(_.image = Image("/resourceGame/images/Star_Grey.png"))
      case 4 =>
        val goldStars = starList.take(4)
        goldStars.foreach(_.image = Image("/resourceGame/images/Star_Gold.png"))
        val greyStars = starList.takeRight(1)
        greyStars.foreach(_.image = Image("/resourceGame/images/Star_Grey.png"))
      case 5 =>
        starList.foreach(_.image = Image("/resourceGame/images/Star_Gold.png"))
    }

    val timeline = new Timeline() // initialize animation timeline
    val lines = score.toResultString.split("\n") // split the print lines
    var displayText = ""
    var delay = 0.0 // delay time for each line

    lines.foreach { line =>
      delay += 0.1
      val keyframe = new KeyFrame( Duration.seconds(delay), _ => {
        displayText += line + "\n"
        scoreDetailsLabel.text <== StringProperty(displayText).delegate
      })
      timeline.getKeyFrames.add(keyframe)
    }

    delay += 0.5
    val finalKeyFrame = new KeyFrame( Duration.seconds(delay), _ => {
      totalScoreLabel.text <== StringProperty(score.totalScore.toString).delegate
      starList.foreach(_.visible = true)
      suImage.visible = true
      returnToMainMenuButton.disable = false
    })
    timeline.getKeyFrames.add(finalKeyFrame)

    timeline.play()
  }
