package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{Label, TableColumn, TableView}
import scalafx.Includes.*
import resourceGame.MainApp
import resourceGame.model.Player
import scalafx.collections.ObservableBuffer

@FXML
class LeaderboardController():

  @FXML private var leaderboardTable: TableView[Player] = _
  @FXML private var playerColumn: TableColumn[Player, String] = _
  @FXML private var scoreColumn: TableColumn[Player, Int] = _

  @FXML private var bestFarmerLabel: Label = _

  private var sortedPlayerBuffer: ObservableBuffer[Player] = _

  @FXML def handleReturnToMainMenu(): Unit = {
    // return to main menu
    MainApp.showMainMenu()
  }

  def initializeLeaderboard(): Unit = {
    // initialize table's cell values
    sortedPlayerBuffer = MainApp.playerData.sortBy(-_.highestScore.value)
    leaderboardTable.items = sortedPlayerBuffer
    bestFarmerLabel.text <== sortedPlayerBuffer.head.username.delegate
    // initialize column's cell values
    playerColumn.cellValueFactory = {
      _.value.username
    }
    scoreColumn.cellValueFactory = {
      _.value.highestScore
    }

  }

