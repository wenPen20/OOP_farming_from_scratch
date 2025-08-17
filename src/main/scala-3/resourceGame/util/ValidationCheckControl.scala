package resourceGame.util

import resourceGame.model.Player

object ValidationCheckControl: //modified and referenced from ChatGPT

  // checks for null text values
  def nullChecking(input: String): Boolean = input == null || input.trim.isEmpty // returns true if empty

  // regex
  def validCharacterUsername(username: String): Boolean = {
    username.matches("^[a-zA-Z0-9_]+$") // regex only allows alphanumeric and underscores
  }

  // checks existence of player username in database
  def usernameExist(username: String): Boolean = {
    val player = new Player(username, "")
    player.isExist
  }

  // verifies player username in database
  def detailsMatch(username: String, password: String): Boolean = {
    val player = new Player(username, password)
    player.isMatch
  }

  // password validation of length 8, 1 uppercase, 1 lowercase, 1 special character
  def isValidPassword(password: String): Boolean = {
    password.length >= 8 &&
    password.exists(_.isLower) &&
    password.exists(_.isUpper) &&
    password.exists(character => "!@#$%^&*()_+{}[]|:;,.<>?".contains(character))
  }

end ValidationCheckControl
