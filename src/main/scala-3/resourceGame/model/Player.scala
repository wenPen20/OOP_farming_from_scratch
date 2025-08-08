package resourceGame.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

class Player (_username: String, _password: String):
  def this() = this(null, null)

  var username = new StringProperty(_username)
  var password = new StringProperty(_password)
  var highestScore = new ObjectProperty[Int]()
