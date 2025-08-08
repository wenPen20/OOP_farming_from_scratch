package resourceGame.view

import javafx.fxml.{FXML, FXMLLoader}
import resourceGame.MainApp
import resourceGame.MainApp.{getClass, menuStage, rootPane}
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.Includes.*
import scalafx.scene.Scene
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
  }

  @FXML
  def handleExitGame(): Unit =
    // exit game application
    System.exit(0)
