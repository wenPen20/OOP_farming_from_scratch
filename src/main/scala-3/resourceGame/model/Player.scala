package resourceGame.model

import resourceGame.util.Database
import scalafx.beans.property.{ObjectProperty, StringProperty}
import scalikejdbc.*

import scala.util.Try

class Player (_username: String, _password: String) extends Database:
  def this() = this(null, null)

  var username = new StringProperty(_username)
  var password = new StringProperty(_password)
  var highestScore = new ObjectProperty[Int]()

  def updatePlayerData(score: Int): Unit = {
    if (this.highestScore.value < score) then {
      this.highestScore.value = score
    }
    this.save()
  }

  def save(): Try[Int] =
    if (!(isExist)) then
      Try(DB autoCommit { implicit session =>
        sql"""
            INSERT INTO player (username, password,
            highestScore) VALUES
            (${username.value},${password.value},${highestScore.value})
          """.update.apply()
      })
    else
      Try(DB autoCommit { implicit session =>
        sql"""
            UPDATE player
            SET
            username = ${username.value},
            password = ${password.value},
            highestScore = ${highestScore.value}
            WHERE username = ${username.value}
            AND password = ${password.value}
            """.update.apply()
      })
    end if
  end save

  def delete(): Try[Int] =
    Try {
      if (isExist) then
        DB autoCommit { implicit session =>
          sql"""
              DELETE FROM player
              WHERE username = ${username.value}
              AND password = ${password.value}
            """.update.apply()
        }
      else
        0 // Don't throw, just return 0 deleted rows
    }

  def isExist: Boolean =
    DB readOnly { implicit session =>
      sql"""
        SELECT * FROM player WHERE
        username = ${username.value}
      """.map(rs => rs.string("username")).single.apply()
    } match
      case Some(x) => true
      case None => false
  end isExist

  def isMatch: Boolean =
    DB readOnly { implicit session =>
      sql"""
        SELECT * FROM player WHERE
        username = ${username.value}
        AND password = ${password.value}
      """.map(rs => rs.string("username")).single.apply()
    } match
      case Some(x) => true
      case None => false
  end isMatch

end Player

object Player extends Database:

  def apply(_username: String, _password: String, _highestScore: Int = 0): Player =
    new Player(_username, _password):
      highestScore.value = _highestScore

  end apply

  def initializeTable(): Boolean =
    DB autoCommit { implicit session =>
      sql"""
          CREATE TABLE player (
            id int NOT NULL GENERATED ALWAYS AS IDENTITY
            (START WITH 1, INCREMENT BY 1),
            username varchar(64),
            password varchar(64),
            highestScore int
            )
        """.execute.apply()
    }
  end initializeTable

  def getAllPlayers: List[Player] =
    DB readOnly { implicit session =>
      sql"SELECT * FROM player".map(rs => Player(
        rs.string("username"), rs.string("password"),
        rs.int("highestScore")
      )).list.apply()
    }
  end getAllPlayers

  // New function to get a specific player by username, referenced from ChatGPT
  def getPlayerByUsername(username: String): Option[Player] =
    DB readOnly { implicit session =>
      sql"SELECT * FROM player WHERE username = $username"
        .map(rs => Player(
          rs.string("username"),
          rs.string("password"),
          rs.int("highestScore")
        )).single.apply()
    }

end Player
