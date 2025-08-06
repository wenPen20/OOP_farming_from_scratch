package resourceGame

import javafx.fxml.FXMLLoader
import resourceGame.view.{AboutController, MainMenuController, WelcomeController}
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.scene.Scene
import scalafx.Includes.*
import scalafx.stage.Modality.ApplicationModal
import scalafx.stage.StageStyle.Undecorated
import scalafx.stage.{Stage, StageStyle}

import java.net.URL

object MainApp extends JFXApp3:

  var rootPane: Option[javafx.scene.layout.BorderPane] = None
  override def start(): Unit = {

    val rootLayoutResource: URL = getClass.getResource("/resourceGame/view/RootLayout.fxml")
    val loader = new FXMLLoader(rootLayoutResource)
    val rootLayout = loader.load[javafx.scene.layout.BorderPane]()
    rootPane = Option(loader.getRoot[javafx.scene.layout.BorderPane]())   //initialize

    stage = new PrimaryStage():
      title = "Resource Game"
      scene = new Scene():
        root = rootLayout

    showWelcome() //first window

  }
  end start

  // show welcome window as first popup window
  def showWelcome(): Boolean =
    val welcomePage = getClass.getResource("/resourceGame/view/Welcome.fxml")
    val loader = new FXMLLoader(welcomePage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val welcomeWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated)  // disables minimize, maximize and close button bars. Modified from Java code in StackOverflow
      title = "Title Screen"
      scene = new Scene():
        root = pane
    val controller = loader.getController[WelcomeController]()
    controller.welcomeStage = Option(welcomeWindow)
    welcomeWindow.showAndWait() // popup welcome window

    controller.clicked

  end showWelcome

  // show home window in the root pane
  def showMainMenu(): Unit =
    val mainMenuPage = getClass.getResource("/resourceGame/view/MainMenu.fxml")
    val loader = new FXMLLoader(mainMenuPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val mainMenuWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars. Modified from Java code in StackOverflow
      title = "Main Menu"
      scene = new Scene():
        root = pane
    val controller = loader.getController[MainMenuController]()
    controller.mainMenuStage = Option(mainMenuWindow)
    mainMenuWindow.showAndWait() // popup welcome window


  end showMainMenu

  def showGameScene(): Unit =
    // show home window in the root pane
    val gameScenePage = getClass.getResource("/resourceGame/view/GameScene.fxml")
    val loader = new FXMLLoader(gameScenePage)
    val pane = loader.load[javafx.scene.layout.AnchorPane]()
    rootPane.foreach(_.setCenter(pane))

  end showGameScene


  def showAbout(): Unit =
    val aboutPage = getClass.getResource("/resourceGame/view/About.fxml")
    val loader = new FXMLLoader(aboutPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val aboutWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars. Modified from Java code in StackOverflow
      title = "Main Menu"
      scene = new Scene():
        root = pane
    val controller = loader.getController[AboutController]()
    controller.aboutStage = Option(aboutWindow)
    aboutWindow.showAndWait()
    
  end showAbout


end MainApp
