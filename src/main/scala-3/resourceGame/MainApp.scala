package resourceGame

import javafx.fxml.FXMLLoader
import scalafx.application.JFXApp3
import scalafx.application.JFXApp3.PrimaryStage
import scalafx.scene.Scene
import scalafx.Includes.*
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

  // show welcome window
  def showWelcome(): Unit =
    val welcomePage = getClass.getResource("/resourceGame/view/Welcome.fxml")
    val loader = new FXMLLoader(welcomePage)
    val pane = loader.load[javafx.scene.layout.AnchorPane]()
    rootPane.foreach(_.setCenter(pane))

  end showWelcome
  

  def showAbout(): Unit =


    ???

end MainApp
