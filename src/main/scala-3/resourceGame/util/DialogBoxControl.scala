package resourceGame.util

import resourceGame.MainApp
import resourceGame.model.{AnimalPlot, BuildingPlot, FarmPlot, Plot}
import scalafx.scene.control.{Alert, ButtonType}

object DialogBoxControl:

//  def handleExitClose(exitNum: Int, dialogType: Int): Boolean = {
//    
//  }
  
  def registrationLoginDialog(dialogNum : Int, dialogType: Int): Unit = {
    var headText: String = ""
    var contText: String = ""

    dialogType match {
      case 1 => // information successful login/register
        dialogNum match {
          case 1 => contText = "Player successfully registered!"
          case 2 => contText = "Login successful!"
        }
        val alert = new Alert(Alert.AlertType.Information):
          initOwner(MainApp.stage)
          title = "Action Successful"
          headerText = headText
          contentText = contText
        alert.showAndWait()
      case 2 => // alert of wrong password or username
        dialogNum match {
          case 1 => contText = "Username and password must not be empty."
          case 2 => contText = "Username can only contain alphanumeric characters."
          case 3 => contText = "Username already exists."
          case 4 => contText = "Password must be at least 8 characters long, and contain at least one uppercase, lowercase, and special character."

          case 5 => contText = "Player not registered."
          case 6 => contText = "Incorrect username or password."
          case 7 => contText = "Player not found."
        }
        val alert = new Alert(Alert.AlertType.Warning):
          initOwner(MainApp.stage)
          title = "Input Error"
          headerText = headText
          contentText = contText
        alert.showAndWait()
    }
    
  }
  
  def confirmExitQuitGame(dialogueType: Int): Boolean = {
    var headText: String = ""
    var contText: String = ""
    
    dialogueType match
      case 1 => // return to main menu
        headText = s"You are about to return to main menu."
        contText = s"Are you sure?"
      case 2 =>
        headText = s"You are about to log out."
        contText = s"Are you sure?"
      case 3 =>
        headText = s"You are about to exit game."
        contText = s"Are you sure?"

    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = headText
      contentText = contText
    // Show alert and wait for response
    val result = alert.showAndWait()
    result match {
      case Some(ButtonType.OK) =>
        alert.close()
        true
      case Some(ButtonType.Cancel) =>
        alert.close()
        false
    }
  }
  
  def confirmNextSeason(dialogueType: Int): Boolean = {
    var headText: String = ""
    var contText: String = ""

    dialogueType match
      case 1 => // enough resources
        headText = s"Proceed to Next Season?"

        // Confirmation alert
        val alert = new Alert(Alert.AlertType.Confirmation):
          initOwner(MainApp.stage)
          title = "Confirm Action"
          headerText = headText
        // Show alert and wait for response
        val result = alert.showAndWait()
        result match {
          case Some(ButtonType.OK) =>
            alert.close()
            true
          case Some(ButtonType.Cancel) =>
            alert.close()
            false
        }

      case 2 => // not enough resources
        headText = s"Not enough Money, Water, or Fodder for next season "
        contText = s"The game will end if you proceed, and this season's progress will not be saved. Do you still wish to continue?"

        // Confirmation alert
        val alert = new Alert(Alert.AlertType.Confirmation):
          initOwner(MainApp.stage)
          title = "Insufficient Resources"
          headerText = headText
          contentText = contText
        // Show alert and wait for response
        val result = alert.showAndWait()
        result match {
          case Some(ButtonType.OK) =>
            alert.close()
            true
          case Some(ButtonType.Cancel) =>
            alert.close()
            false
        }
  }

  def prerequisite(dialogueType:Int): Unit = {
    var headText: String = ""

    dialogueType match
      case 1 =>
        headText = s"Unlock the Farm House first!"
      case 2 =>
        headText = s"Unlock the Water Tank first!"
      case 3 =>
        headText = s"Unlock the Barn House first!"

    // Confirmation alert
    val alert = new Alert(Alert.AlertType.Information):
      initOwner(MainApp.stage)
      title = "Prerequisites Not Met!"
      headerText = headText
    // Show alert and wait for response
    val result = alert.showAndWait()
  }

  // confirmation prompt with money cost
  def confirmPlotAction(plot: Plot, dialogValue: Int): Boolean = {
    var headText: String = ""
    
      plot match
        case buildingPlot: BuildingPlot => // farm house
          buildingPlot.id match
            case 1 =>
              headText = s"Spend $dialogValue money to unlock Farm House?"
            case 2 => // water tank
              headText = s"Spend $dialogValue money to unlock Water Tank?"
            case 3 => // barn house
              headText = s"Spend $dialogValue money to unlock Barn House?"
        case farmPlot: FarmPlot =>
          headText = s"Spend $dialogValue money to unlock Farm Plot?"
        case animalPlot: AnimalPlot => // animal pen
          headText = s"Spend $dialogValue money to unlock Animal Pen?"
    
    // Confirmation alert
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = headText
    // Show alert and wait for response
    val result = alert.showAndWait()
    result match {
      case Some(ButtonType.OK) =>
        alert.close()
        true
      case Some(ButtonType.Cancel) =>
        alert.close()
        false
    }
  }

  // generic confirmation prompt
  def confirmAction(): Boolean = {
    // Confirmation alert
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = "Are you sure?"
    // Show alert and wait for response
    val result = alert.showAndWait()
    result match {
      case Some(ButtonType.OK) =>
        alert.close()
        true
      case Some(ButtonType.Cancel) =>
        alert.close()
        false
    }
  }

end DialogBoxControl
