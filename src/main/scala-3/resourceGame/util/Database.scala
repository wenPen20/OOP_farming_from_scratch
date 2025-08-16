package resourceGame.util

import resourceGame.model.Player
import scalikejdbc.*

trait Database:
  val derbyDriverClassname =
    "org.apache.derby.jdbc.EmbeddedDriver"
  val dbURL = "jdbc:derby:myDB;create=true;"
  // initialize JDBC driver & connection pool
  Class.forName(derbyDriverClassname)
  ConnectionPool.singleton(dbURL, "me", "mine")

  // ad-hoc session provider on the REPL
  given AutoSession = AutoSession

end Database

object Database extends Database:
  def setupDB() =
    if (!hasDBInitialize) then
      Player.initializeTable()

  def hasDBInitialize: Boolean =
    DB getTable "Player" match
      case Some(x) => true
      case None => false
  
end Database

