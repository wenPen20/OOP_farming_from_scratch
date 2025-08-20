package resourceGame

import javafx.fxml.FXMLLoader
import resourceGame.model.{Crop, Player, Produce, Score}
import resourceGame.util.{Database, SoundControl}
import resourceGame.view.{AboutController, ConvertController, GameModeSelectController, GameSceneController, GameSceneRootLayoutController, GameSettingsController, HowToPlayController, LeaderboardController, MainMenuController, MarketController, RegisterController, ResultController, SeasonSummaryController, WelcomeController}

import scala.collection.mutable.ArrayBuffer
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.scene.Scene
import scalafx.Includes.*
import scalafx.collections.ObservableBuffer
import scalafx.scene.image.Image
import scalafx.stage.Modality.{ApplicationModal, WindowModal}
import scalafx.stage.StageStyle.Undecorated
import scalafx.stage.{Stage, StageStyle}

import java.net.URL

object MainApp extends JFXApp3:

  // setup db
  val database: Database.type = Database
  database.setupDB()
  var currentPlayer: Player = _

  private val soundControl: SoundControl.type = SoundControl

  val playerData = new ObservableBuffer[Player]()

  // setup stage variables
  private var rootPane: Option[javafx.scene.layout.BorderPane] = None
  private var menuStage: Option[Stage] = _
  private var gameSceneStage: Option[Stage] = _
  private var gameSceneController: GameSceneController = _

  override def start(): Unit = {

    // initialize scene resources
    val rootLayoutResource: URL = getClass.getResource("/resourceGame/view/MenuRootLayout.fxml")
    val loader = new FXMLLoader(rootLayoutResource)
    val rootLayout = loader.load[javafx.scene.layout.BorderPane]()
    rootPane = Option(loader.getRoot[javafx.scene.layout.BorderPane]())   //initialize

    menuStage = Some( new PrimaryStage():
      title = "Farming From Scratch"
      icons += new Image(getClass.getResource(
        "/resourceGame/images/Wheat_Bundled.png").toExternalForm)
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = rootLayout
    )
    showWelcome() //first window

  }
  end start

  // show welcome window as first popup window
  def showWelcome(): Unit =
    val welcomePage = getClass.getResource("/resourceGame/view/Welcome.fxml")
    val loader = new FXMLLoader(welcomePage)
    val pane = loader.load[javafx.scene.layout.AnchorPane]()
    pane.stylesheets = Seq("/resourceGame/css/MenuUI.css")
    rootPane.foreach(_.setCenter(pane))
    val controller = loader.getController[WelcomeController]()
      controller.initializeWelcome()
  end showWelcome

  def showRegister(): Unit =
    val registerPage = getClass.getResource("/resourceGame/view/Register.fxml")
    val loader = new FXMLLoader(registerPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val registerWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Registration"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = pane
    val controller = loader.getController[RegisterController]()
    controller.registerStage = Option(registerWindow)
    controller.initializeRegister()
    registerWindow.showAndWait()

  end showRegister

  // show home window in the root pane
  def showMainMenu(): Unit =

    val rootLayoutResource: URL = getClass.getResource("/resourceGame/view/MenuRootLayout.fxml")
    val loader = new FXMLLoader(rootLayoutResource)
    val rootLayout = loader.load[javafx.scene.layout.BorderPane]()
    rootPane = Option(loader.getRoot[javafx.scene.layout.BorderPane]()) //initialize
    menuStage = Some( new PrimaryStage():
      title = "Farming From Scratch"
      icons += new Image(getClass.getResource(
        "/resourceGame/images/Wheat_Bundled.png").toExternalForm)
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = rootLayout
      )

    val mainMenuPage = getClass.getResource("/resourceGame/view/MainMenu.fxml")
    val menuLoader = new FXMLLoader(mainMenuPage)
    val pane = menuLoader.load[javafx.scene.layout.AnchorPane]()
    pane.stylesheets = Seq("/resourceGame/css/MenuUI.css")
    rootPane.foreach(_.setCenter(pane))
    val mainMenuController = menuLoader.getController[MainMenuController]
    soundControl.loadMusic("/resourceGame/audio/Hill_of_Wind.mp3", 1)
    mainMenuController.initializeMainMenu()

  end showMainMenu

  def showGameScene(gameModeNumber: Int): Unit =
    // show home window in the root pane
    val gameSceneRootLayout = getClass.getResource("/resourceGame/view/GameSceneRootLayout.fxml")
    val rootLoader = new FXMLLoader(gameSceneRootLayout)
    val rootLayout = rootLoader.load[javafx.scene.layout.BorderPane]()
    rootPane = Option(rootLoader.getRoot[javafx.scene.layout.BorderPane]()) //initialize
    gameSceneStage = Some( new PrimaryStage():
      title = "Farming From Scratch"
      icons += new Image(getClass.getResource(
        "/resourceGame/images/Wheat_Bundled.png").toExternalForm)
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
        root = rootLayout
      )
    val rootController = rootLoader.getController[GameSceneRootLayoutController]

    val gameScenePage = getClass.getResource("/resourceGame/view/GameScene.fxml")
    val loader = new FXMLLoader(gameScenePage)
    val pane = loader.load[javafx.scene.layout.AnchorPane]()
    pane.stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
    rootPane.foreach(_.setCenter(pane))
    gameSceneController = loader.getController[GameSceneController]
    gameSceneController.gameMode = gameModeNumber
    gameSceneController.rootBorderPane = rootPane
    soundControl.loadMusic("/resourceGame/audio/Country_of_Learning.mp3", 2)
    gameSceneController.initializeGameResources()
    
  end showGameScene

  def showGameSettings(): Unit =
    val gameSettingsPage = getClass.getResource("/resourceGame/view/GameSettings.fxml")
    val loader = new FXMLLoader(gameSettingsPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val gameSettingsWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Game Settings"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = pane
    val controller = loader.getController[GameSettingsController]()
    controller.gameSettingsStage = Option(gameSettingsWindow)
    gameSettingsWindow.showAndWait()
    
  end showGameSettings

  def showLeaderboard(): Unit = {
    playerData.clear()
    playerData ++= Player.getAllPlayers // refresh leaderboard each time it is called
    val leaderboardPage = getClass.getResource("/resourceGame/view/Leaderboard.fxml")
    val leaderboardLoader = new FXMLLoader(leaderboardPage)
    val pane = leaderboardLoader.load[javafx.scene.layout.AnchorPane]()
    pane.stylesheets = Seq("/resourceGame/css/MenuUI.css")
    rootPane.foreach(_.setCenter(pane))
    val leaderboardController = leaderboardLoader.getController[LeaderboardController]
    leaderboardController.initializeLeaderboard()
  }

  end showLeaderboard

  def showHowToPlay(): Unit = {
    val howToPlayPage = getClass.getResource("/resourceGame/view/HowToPlay.fxml")
    val loader = new FXMLLoader(howToPlayPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val howToPlayWindow = new Stage():
      initOwner(stage)
      initModality(WindowModal)
      icons += new Image(getClass.getResource(
        "/resourceGame/images/Wheat_Bundled.png").toExternalForm)
      title = "How To Play"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = pane
    val controller = loader.getController[HowToPlayController]()
    controller.howToPlayStage = Option(howToPlayWindow)
    controller.tabPane.getSelectionModel.select(-1) // do not select a tab on startup
    howToPlayWindow.showAndWait()
  }

  def showAbout(): Unit =
    val aboutPage = getClass.getResource("/resourceGame/view/About.fxml")
    val loader = new FXMLLoader(aboutPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val aboutWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Main Menu"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = pane
    val controller = loader.getController[AboutController]()
    controller.aboutStage = Option(aboutWindow)
    aboutWindow.showAndWait()

  end showAbout

  def showGameModeSelect(): Unit =
    val gameModeSelectPage = getClass.getResource("/resourceGame/view/GameModeSelect.fxml")
    val loader = new FXMLLoader(gameModeSelectPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val gameModeSelectWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Select Game Mode"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/MenuUI.css")
        root = pane
    val controller = loader.getController[GameModeSelectController]()
    controller.gameModeSelectStage = Option(gameModeSelectWindow)
    gameModeSelectWindow.showAndWait()

  end showGameModeSelect
  
  def showMarket(currentCrops: ArrayBuffer[Crop], currentAnimalProduce: ArrayBuffer[Produce], currentSeason: String): Unit =
    val marketPage = getClass.getResource("/resourceGame/view/Market.fxml")
    val loader = new FXMLLoader(marketPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val marketWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Market"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
        root = pane
    val controller = loader.getController[MarketController]()
    controller.mainController = gameSceneController
    controller.marketStage = Option(marketWindow)
    controller.initializeMarket(currentCrops, currentAnimalProduce, currentSeason)

    marketWindow.showAndWait()
    
  end showMarket

  def showConvert(currentCrops: ArrayBuffer[Crop]): Unit =
    val convertPage = getClass.getResource("/resourceGame/view/Convert.fxml")
    val loader = new FXMLLoader(convertPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val convertWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Convert"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
        root = pane
    val controller = loader.getController[ConvertController]()
    controller.mainController = gameSceneController
    controller.convertStage = Option(convertWindow)
    controller.initializeConvert(currentCrops)

    convertWindow.showAndWait()

  end showConvert

  def showSeasonSummary(score: Score): Unit =
    val seasonSummaryPage = getClass.getResource("/resourceGame/view/SeasonSummary.fxml")
    val loader = new FXMLLoader(seasonSummaryPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val seasonSummaryWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Season Summary"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
        root = pane
    val controller = loader.getController[SeasonSummaryController]()
    controller.seasonSummaryStage = Option(seasonSummaryWindow)
    controller.initializeSeasonSummary(score)

    seasonSummaryWindow.showAndWait()

  end showSeasonSummary
  
  def showResult(score: Score, gameModeNumber: Int): Unit =
    val resultPage = getClass.getResource("/resourceGame/view/Result.fxml")
    val loader = new FXMLLoader(resultPage)
    loader.load
    val pane = loader.getRoot[javafx.scene.layout.AnchorPane]()
    val resultWindow = new Stage():
      initOwner(stage)
      initModality(ApplicationModal)
      initStyle(Undecorated) // disables minimize, maximize and close button bars.
      title = "Result Screen"
      scene = new Scene():
        stylesheets = Seq("/resourceGame/css/GameSceneUI.css")
        root = pane
    val controller = loader.getController[ResultController]()
    controller.resultStage = Option(resultWindow)
    controller.gameModeValue = gameModeNumber
    controller.initializeResult(score)

    resultWindow.showAndWait()

  end showResult
  
end MainApp
