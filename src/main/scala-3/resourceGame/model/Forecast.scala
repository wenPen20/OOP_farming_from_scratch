package resourceGame.model

import resourceGame.view.GameSceneController

import scala.Tuple.FlatMap
import scala.collection.mutable.ArrayBuffer
import scala.util.Random

abstract class Forecast():
  val name: String
  val description: String
  val forecastWeight: Int

end Forecast

object Normal extends Forecast:
  val name: String = "Normal Forecast"
  val description: String = "A normal season, good harvests all-around!"
  val forecastWeight: Int = 8

end Normal

object Drought extends Forecast:
  val name: String = "Drought Forecast"
  val description: String = "The land is dry and there had been no rain in months, water supply this season is 0."
  val forecastWeight: Int = 1

end Drought

object Monsoon extends Forecast:
  val name: String = "Monsoon Forecast"
  val description: String = "It is currently raining heavily! Water supply is now doubled this season."
  val forecastWeight: Int = 2

end Monsoon

object ForecastRandomizer:
  val forecasts = List[Forecast](Normal, Drought, Monsoon)
  var filteredForecasts = ArrayBuffer[Forecast](Normal, Drought, Monsoon)
  var controller: GameSceneController = _
  var currentGameData: GameData = _
  var currentForecast: Forecast = Normal

  val forecastWeights: Map[Forecast, Int] = Map(
    Normal -> Normal.forecastWeight, // Normal has a weight of 8
    Drought -> Drought.forecastWeight, // Drought has a weight of 1
    Monsoon -> Monsoon.forecastWeight // Monsoon has a weight of 2
  )

  // Create a list of forecasts with their weighted occurrences, modified from chatGPT
  def weightedForecasts(forecasts: ArrayBuffer[Forecast]): List[Forecast] = {
    val cumulativeWeights = forecastWeights.flatMap {
      case (forecast, weight) => List.fill(weight)(forecast)
    }.toList
    // Filter the cumulative weights based on the filteredForecasts
    cumulativeWeights.filter(forecasts.contains)
  }

  // Randomly pick a forecast based on the filtered weights
  def randomForecast(): Forecast = {
    val cumulativeWeights = weightedForecasts(filteredForecasts)
    val randomIndex = Random.nextInt(cumulativeWeights.length)
    cumulativeWeights(randomIndex)
  }

  def filterForecast(forecast: Forecast, previousForecast: Forecast): Unit = {
    if isNormal(previousForecast) then {
      filteredForecasts ++= forecasts
    } else {
      filteredForecasts ++= forecasts.filter {
        case previousForecast => false
        case _ => true
      }
    }
  }

  def isNormal(forecast: Forecast): Boolean = {
    forecast match {
      case Normal => true
      case _ => false
    }
  }
end ForecastRandomizer

  