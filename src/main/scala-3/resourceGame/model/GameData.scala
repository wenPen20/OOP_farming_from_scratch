package resourceGame.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

abstract class GameData():
  var money: ObjectProperty[Int]
  var water: ObjectProperty[Int]
  var fodder: ObjectProperty[Int]
  var seasonCount: Int
  var season: StringProperty
  var seasonalWater: Int
  var finalScore: ObjectProperty[Int]
  var plotData: List[Plot] // stores the plot data
  var currentCrops: ArrayBuffer[Crop] // stores the crops harvested this season (planted previous season)
  var trackCurrentCrops:  mutable.Map[Int, Crop]
  var totalCropsHarvested: Int
  var currentAnimals: ArrayBuffer[Animal] // store the animals in the pens this season (bought previous season)
  var currentAnimalProduce: ArrayBuffer[Produce] // store the produce made by animals
  var trackCurrentAnimals:  mutable.Map[Int, Animal]
  var totalAnimalsMaintainedPerSeason: Int
  var totalAnimalProduceMade: Int
  var totalPlotsDeveloped: Int
  var itemsSold: Int
  var itemsConverted: Int
  var currentQuota: Int // stores the seasonal quota
  var quotaIncrement: Int // determines how much quota increments per season

  def copyData(template: GameData): Unit = {
    this.money.set(template.money.value)
    this.water.set(template.water.value)
    this.fodder.set(template.fodder.value)
    this.seasonCount = template.seasonCount
    this.season.set(template.season.value)
    this.seasonalWater = template.seasonalWater
    this.finalScore.set(template.finalScore.value)
    this.plotData = template.plotData
    this.currentCrops = template.currentCrops.clone() // .clone() prevent referencing same contents, suggested by chatGPT
    this.trackCurrentCrops = template.trackCurrentCrops.clone() // .clone() prevent referencing same contents, suggested by chatGPT
    this.totalCropsHarvested = template.totalCropsHarvested
    this.currentAnimals = template.currentAnimals.clone() // .clone() prevent referencing same contents, suggested by chatGPT
    this.currentAnimalProduce = template.currentAnimalProduce.clone() // .clone() prevent referencing same contents, suggested by chatGPT
    this.trackCurrentAnimals = template.trackCurrentAnimals.clone() // .clone() prevent referencing same contents, suggested by chatGPT
    this.totalAnimalsMaintainedPerSeason = template.totalAnimalsMaintainedPerSeason
    this.totalAnimalProduceMade = template.totalAnimalProduceMade
    this.totalPlotsDeveloped = template.totalPlotsDeveloped
    this.itemsSold = template.itemsSold
    this.itemsConverted = template.itemsConverted
    this.currentQuota = template.currentQuota
    this.quotaIncrement = template.quotaIncrement
  }

  def nextSeason(): Unit = {
    val seasons: List[String] = List("Summer", "Autumn", "Winter", "Spring")
    this.seasonCount += 1
    this.season = StringProperty(seasons(seasonCount % seasons.length))
  }
  
  def getSeason(seasonCount: Int): StringProperty = {
    val seasons: List[String] = List("Summer", "Autumn", "Winter", "Spring")
    StringProperty(seasons(seasonCount % seasons.length))
  }

end GameData

object NormalNewGameData extends GameData:
  var money: ObjectProperty[Int] = ObjectProperty[Int](1000)
  var water: ObjectProperty[Int] = ObjectProperty[Int](100)
  var fodder: ObjectProperty[Int] = ObjectProperty[Int](100)
  var seasonCount: Int = 0
  var season: StringProperty = StringProperty("Summer")
  var seasonalWater: Int = 50
  var finalScore: ObjectProperty[Int] = ObjectProperty[Int](0)
  var plotData: List[Plot] = _
  var currentCrops: ArrayBuffer[Crop] = new ArrayBuffer[Crop]()
  var trackCurrentCrops:  mutable.Map[Int, Crop] = mutable.Map[Int, Crop]()
  var totalCropsHarvested: Int = 0
  var currentAnimals: ArrayBuffer[Animal] = new ArrayBuffer[Animal]()
  var currentAnimalProduce: ArrayBuffer[Produce] = new ArrayBuffer[Produce]()
  var trackCurrentAnimals:  mutable.Map[Int, Animal] = mutable.Map[Int, Animal]()
  var totalAnimalsMaintainedPerSeason: Int = 0
  var totalAnimalProduceMade: Int = 0
  var totalPlotsDeveloped: Int = 0
  var itemsSold: Int = 0
  var itemsConverted: Int = 0
  var currentQuota: Int = 0
  var quotaIncrement: Int = 50

end NormalNewGameData

object CurrentGameData extends GameData:
  var money: ObjectProperty[Int] = ObjectProperty[Int](0)
  var water: ObjectProperty[Int] = ObjectProperty[Int](0)
  var fodder: ObjectProperty[Int] = ObjectProperty[Int](0)
  var seasonCount: Int = 0
  var season: StringProperty = StringProperty("")
  var seasonalWater: Int = 0
  var finalScore: ObjectProperty[Int] = ObjectProperty[Int](0)
  var plotData: List[Plot] = _
  var currentCrops: ArrayBuffer[Crop] = _
  var trackCurrentCrops:  mutable.Map[Int, Crop] = _
  var totalCropsHarvested: Int = 0
  var currentAnimals: ArrayBuffer[Animal] = _
  var currentAnimalProduce: ArrayBuffer[Produce] = _
  var trackCurrentAnimals:  mutable.Map[Int, Animal] = _
  var totalAnimalsMaintainedPerSeason: Int = 0
  var totalAnimalProduceMade: Int = 0
  var totalPlotsDeveloped: Int = 0
  var itemsSold: Int = 0
  var itemsConverted: Int = 0
  var currentQuota: Int = 0
  var quotaIncrement: Int = 0

end CurrentGameData


