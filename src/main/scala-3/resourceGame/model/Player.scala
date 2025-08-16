package resourceGame.model

import resourceGame.util.Database
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalikejdbc.*

class Player (_username: String, _password: String) extends Database:
  def this() = this(null, null)

  var username = new StringProperty(_username)
  var password = new StringProperty(_password)
  var highestScore = new ObjectProperty[Int]()

  def initializeTable() =
    DB autoCommit { implicit session =>
      sql"""
          CREATE TABLE person (
            id int NOT NULL GENERATED ALWAYS AS IDENTITY
            (START WITH 1, INCREMENT BY 1),
            username varchar(64),
            password varchar(64),
            highestScore int,
            )
        """.execute.apply()
    }
    
  end initializeTable
  
end Player
