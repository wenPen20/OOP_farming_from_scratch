package resourceGame.model

import resourceGame.view.GameSceneController

import scala.Tuple.FlatMap
import scala.collection.mutable.ArrayBuffer
import scala.util.Random

abstract class Forecast():
  val name: String
  val modifiers: String
  val forecastWeight: Int

end Forecast

object NormalForecast extends Forecast:
  val name: String = "Normal Forecast"
  val modifiers: String = "No modifiers"
  val forecastWeight: Int = 10

end NormalForecast

object DroughtForecast extends Forecast:
  val name: String = "Drought Forecast"
  val modifiers: String = "No water supply"
  val forecastWeight: Int = 1

end DroughtForecast

object MonsoonForecast extends Forecast:
  val name: String = "Monsoon Forecast"
  val modifiers: String = "Water supply gain doubled"
  val forecastWeight: Int = 2

end MonsoonForecast

object ForecastRandomizer:
  val forecasts = List[Forecast](NormalForecast, DroughtForecast, MonsoonForecast)
  var filteredForecasts = ArrayBuffer[Forecast](NormalForecast, DroughtForecast, MonsoonForecast)
  var currentForecast: Forecast = NormalForecast
  var nextForecast: Forecast = _

  val forecastWeights: Map[Forecast, Int] = Map(
    NormalForecast -> NormalForecast.forecastWeight, // Normal has a weight of 8
    DroughtForecast -> DroughtForecast.forecastWeight, // Drought has a weight of 1
    MonsoonForecast -> MonsoonForecast.forecastWeight // Monsoon has a weight of 2
  )

  // Randomly pick a forecast based on the filtered weights
  def randomForecast(): Forecast = {
    val cumulativeWeights = weightedForecasts(filteredForecasts)
    val randomIndex = Random.nextInt(cumulativeWeights.length)
    cumulativeWeights(randomIndex)
  }

  // Create a list of forecasts with their weighted occurrences, modified from chatGPT
  def weightedForecasts(forecasts: ArrayBuffer[Forecast]): List[Forecast] = {
    val cumulativeWeights = forecastWeights.flatMap {
      case (forecast, weight) => List.fill(weight)(forecast)
    }.toList
    // Filter the cumulative weights based on the filteredForecasts
    cumulativeWeights.filter(forecasts.contains)
  }

  def filterForecast(previousForecast: Forecast): Unit = {
    if isNormal(previousForecast) then {
      filteredForecasts ++= forecasts
    } else {
      filteredForecasts ++= forecasts.filter {
        previousForecast => false
      }
    }
  }

  def isNormal(forecast: Forecast): Boolean = {
    forecast match {
      case NormalForecast => true
      case _ => false
    }
  }

end ForecastRandomizer

  