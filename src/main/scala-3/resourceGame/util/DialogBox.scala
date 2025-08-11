package resourceGame.util

import resourceGame.MainApp
import scalafx.scene.control.{Alert, ButtonType}

class DialogBox():
  // confirmation prompt with cost
  def confirmAction(dialogueType: Int, dialogValue: Int): Boolean = {

    var headText: String = ""
    
    dialogueType match
      case 1 => // money
        headText = s"Spend $dialogValue money to do this?"
      case 2 => // water
        headText = s"Spend $dialogValue water to do this?"
      case 3 =>
        headText = s"Spend $dialogValue fodder to do this?"
    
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

end DialogBox
