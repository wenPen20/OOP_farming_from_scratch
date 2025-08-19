package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{Label, TableColumn, TableView}
import scalafx.Includes.*
import resourceGame.MainApp
import resourceGame.model.Player

@FXML
class LeaderboardController():

  @FXML private var leaderboardTable: TableView[Player] = _
  @FXML private var playerColumn: TableColumn[Player, String] = _
  @FXML private var scoreColumn: TableColumn[Player, Int] = _

  @FXML private var bestFarmerLabel: Label = _

  @FXML def handleReturnToMainMenu(): Unit = {
    // return to main menu
    MainApp.showMainMenu()
  }

  def initializeLeaderboard(): Unit = {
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

