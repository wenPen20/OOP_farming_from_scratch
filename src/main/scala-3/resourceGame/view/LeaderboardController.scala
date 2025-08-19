package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{Label, TableColumn, TableView}
import javafx.scene.image.ImageView
import scalafx.Includes.*
import resourceGame.MainApp
import resourceGame.model.Player
import scalafx.beans.property.StringProperty

@FXML
class LeaderboardController():

  @FXML var leaderboardTable: TableView[Player] = _
  @FXML var playerColumn: TableColumn[Player, String] = _
  @FXML var scoreColumn: TableColumn[Player, Int] = _

  @FXML var bestFarmerLabel: Label = _

  @FXML def handleReturnToMainMenu(): Unit = {
    // return to main menu
    MainApp.showMainMenu()
  }

  def initializeLeaderboard() = {
    // initialize table's cell values
    leaderboardTable.items = MainApp.playerData.sortBy(-_.highestScore.value)
    bestFarmerLabel.text <== MainApp.playerData.head.username.delegate
    // initialize column's cell values
    playerColumn.cellValueFactory = {
      _.value.username
    }
    scoreColumn.cellValueFactory = {
      _.value.highestScore
    }

  }

