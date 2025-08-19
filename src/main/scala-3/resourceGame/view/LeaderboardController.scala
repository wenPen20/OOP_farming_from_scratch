package resourceGame.view

import javafx.fxml.FXML
import javafx.scene.control.{TableColumn, TableView}
import javafx.scene.image.ImageView
import scalafx.Includes.*
import resourceGame.MainApp
import resourceGame.model.Player

@FXML
class LeaderboardController():

  @FXML var leaderboardTable: TableView[Player] = _
  @FXML var playerColumn: TableColumn[Player, String] = _
  @FXML var scoreColumn: TableColumn[Player, Int] = _

  @FXML var suImage: ImageView = _

  @FXML def handleReturnToMainMenu(): Unit = {
    // return to main menu
    MainApp.showMainMenu()
  }

  def initializeLeaderboard() = {
    // initialize table's cell values
    leaderboardTable.items = MainApp.playerData.sortBy(-_.highestScore.value)
    // initialize column's cell values
    playerColumn.cellValueFactory = {
      _.value.username
    }
    scoreColumn.cellValueFactory = {
      _.value.highestScore
    }

  }

