package resourceGame.view

import javafx.animation.{KeyFrame, Timeline}
import javafx.fxml.{FXML, FXMLLoader}
import javafx.scene.control.{Button, Label}
import javafx.scene.image.ImageView
import javafx.util.Duration
import resourceGame.MainApp
import resourceGame.MainApp.rootPane
import resourceGame.model.Score
import scalafx.Includes.*
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.beans.property.StringProperty
import scalafx.scene.Scene
import scalafx.stage.Stage

import java.net.URL

@FXML
class ResultController():
  // MODEL PROPERTY

  @FXML var star1: ImageView = _
  @FXML var star2: ImageView = _
  @FXML var star3: ImageView = _
  @FXML var star4: ImageView = _
  @FXML var star5: ImageView = _

  @FXML var suImage: ImageView = _

  @FXML var returnToMainMenuButton: Button = _

  @FXML var scoreDetailsLabel: Label = _
  @FXML var totalScoreLabel: Label = _

  @FXML
  def handleReturnToMainMenu(): Unit = {
    // return to Main Menu
    resultStage.foreach(_.close())
    MainApp.showMainMenu()
  }

  // STAGE PROPERTY
  var resultStage: Option[Stage] = None

  // RETURN PROPERTY

  def initializeResult(score: Score): Unit = {

    score.stringPropertyScore = StringProperty(score.toResultString())

    totalScoreLabel.text <== StringProperty("").delegate

    val timeline = new Timeline()

    val lines = score.toResultString().split("\n") // split the lines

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
      returnToMainMenuButton.disable = false
    })
    timeline.getKeyFrames.add(finalKeyFrame)

    timeline.play()
  }
