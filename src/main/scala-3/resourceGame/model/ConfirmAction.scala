package resourceGame.model

import resourceGame.MainApp
import scalafx.scene.control.{Alert, ButtonType}

class ConfirmAction():

  // confirmation prompt with cost
  def confirmAction(cost: Int): Boolean = {
    // Confirmation alert
    val alert = new Alert(Alert.AlertType.Confirmation):
      initOwner(MainApp.stage)
      title = "Confirm Action"
      headerText = s"Spend $cost to do this?"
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

end ConfirmAction
