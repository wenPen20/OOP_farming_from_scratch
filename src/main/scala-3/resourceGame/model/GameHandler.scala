package resourceGame.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

class GameHandler():

  // initialize variables for games
  private var money = ObjectProperty[Int](1000)
  private var water = ObjectProperty[Int](100)
  private var fodder = ObjectProperty[Int](0)
  private var season = StringProperty("Summer")
  private var score = ObjectProperty[Int](0)



