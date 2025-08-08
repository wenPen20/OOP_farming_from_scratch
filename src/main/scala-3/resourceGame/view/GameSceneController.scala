package resourceGame.view

import javafx.fxml.FXML
import scalafx.beans.property.{ObjectProperty, StringProperty}

@FXML
class GameSceneController():

  // initialize variables for games
  private var money = ObjectProperty[Int](1000)
  private var water = ObjectProperty[Int](100)
  private var fodder = ObjectProperty[Int](0)
  private var season = StringProperty("Summer")
  private var score = ObjectProperty[Int](0)

  def unlock(): Unit =
    ???

  def buy(): Unit =
    ???

  def sell(): Unit =
    ???

  def handleDisplay(): Unit =
    ???


