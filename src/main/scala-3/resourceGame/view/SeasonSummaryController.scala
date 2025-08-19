package resourceGame.view

import javafx.animation.{KeyFrame, Timeline}
import javafx.fxml.FXML
import javafx.scene.control.{Button, Label}
import javafx.util.Duration
import resourceGame.model.Score
import scalafx.Includes.*
import scalafx.beans.property.StringProperty
import scalafx.stage.Stage

@FXML
class SeasonSummaryController():

  // MODEL PROPERTY
  @FXML private var seasonSummaryDetailsLabel: Label = _
  @FXML private var seasonalScoreLabel: Label = _

  @FXML private var nextSeasonButton: Button = _

  @FXML def handleNextSeason(): Unit = {
    seasonSummaryStage.foreach(_.close())
  }

  // STAGE PROPERTY
  var seasonSummaryStage: Option[Stage] = None

  // RETURN PROPERTY

  def initializeSeasonSummary(score: Score): Unit = {

    // initialize summary items
    score.obtainSeasonalScore()
    seasonalScoreLabel.text <== StringProperty("").delegate

    val timeline = new Timeline() // initialize animation timeline
    val lines = score.toSeasonSummaryString().split("\n") // split the print lines
    var displayText = ""
    var delay = 0.0 // delay time for each line

    lines.foreach { line =>
      delay += 0.1
      val keyframe = new KeyFrame(Duration.seconds(delay), _ => {
        displayText += line + "\n"
        seasonSummaryDetailsLabel.text <== StringProperty(displayText).delegate
      })
      timeline.getKeyFrames.add(keyframe)
    }

    delay += 0.5
    val finalKeyFrame = new KeyFrame(Duration.seconds(delay), _ => {
      seasonalScoreLabel.text <== StringProperty(score.seasonalScore.toString).delegate
      nextSeasonButton.disable = false
    })
    timeline.getKeyFrames.add(finalKeyFrame)

    timeline.play()
  }