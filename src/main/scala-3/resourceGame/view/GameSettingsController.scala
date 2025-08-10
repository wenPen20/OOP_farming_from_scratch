package resourceGame.view

import javafx.fxml.{FXML, FXMLLoader}
import resourceGame.MainApp
import resourceGame.MainApp.{getClass, menuStage, rootPane}
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.Includes.*
import scalafx.scene.Scene
import scalafx.scene.control.{Alert, ButtonType}
import scalafx.stage.Stage

import java.net.URL

@FXML
class GameSettingsController():

  var gameSettingsStage: Option[Stage] = None

  @FXML
  def handleReturn(): Unit = {
    // close the game settings modal
    gameSettingsStage.foreach(_.close())
  }

  @FXML
  def handleMainMenu(): Unit = {

    // Confirmation alert before returning to login page
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "You are about to return to main menu."
      contentText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()

    result match {
      case Some(ButtonType.OK) =>
        // return to Main Menu
        gameSettingsStage.foreach(_.close())
        val rootLayoutResource: URL = getClass.getResource("/resourceGame/view/MenuRootLayout.fxml")
        val loader = new FXMLLoader(rootLayoutResource)
        val rootLayout = loader.load[javafx.scene.layout.BorderPane]()
        rootPane = Option(loader.getRoot[javafx.scene.layout.BorderPane]())
        MainApp.menuStage = new PrimaryStage():
          title = "Farming From Scratch"
          scene = new Scene():
            root = rootLayout

        MainApp.showMainMenu()
      case Some(ButtonType.Cancel) =>
        alert.close() // close alert
    }
  }

  @FXML
  def handleExitGame(): Unit =

    // Confirmation alert before returning to login page
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "You are about to exit game."
      contentText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()

    result match {
      case Some(ButtonType.OK) =>
        // exit game application
        System.exit(0)
      case Some(ButtonType.Cancel) =>
        alert.close() // close alert
    }

