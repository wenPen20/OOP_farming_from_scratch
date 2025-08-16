package resourceGame.model

abstract class Score():
  var totalScore: Int
  var seasonalScore: Int
  var currentMoneyScore: Int
  var currentWaterScore: Int
  var currentFodderScore: Int
  var seasonCountScore: Int
  var cropsHarvestedScore: Int
  var animalsMaintainedScore: Int
  var animalProduceScore: Int
  var plotsDevelopedScore: Int
  var itemsSoldScore: Int
  var itemsConvertedScore: Int

  override def toString: String =
    s"Total Score: $totalScore \n" +
    s"Seasonal Score: $seasonalScore \n" +
    s"currentMoneyScore: $currentMoneyScore \n" +
    s"currentWaterScore: $currentWaterScore \n" +
    s"currentFodderScore: $currentFodderScore \n" +
    s"seasonCountScore: $seasonCountScore \n" +
    s"cropsHarvestedScore: $cropsHarvestedScore \n" +
    s"animalsMaintainedScore: $animalsMaintainedScore \n" +
    s"animalProduceScore: $animalProduceScore \n" +
    s"plotsDevelopedScore: $plotsDevelopedScore \n" +
    s"itemsSoldScore: $itemsSoldScore \n" +
    s"itemsConvertedScore: $itemsConvertedScore \n"

end Score

object ScoreData extends Score:
  var totalScore: Int = 0
  var seasonalScore: Int = 0
  var currentMoneyScore: Int = 0
  var currentWaterScore: Int = 0
  var currentFodderScore: Int = 0
  var seasonCountScore: Int = 0
  var cropsHarvestedScore: Int = 0
  var animalsMaintainedScore: Int = 0
  var animalProduceScore: Int = 0
  var plotsDevelopedScore: Int = 0
  var itemsSoldScore: Int = 0
  var itemsConvertedScore: Int = 0

  var currentGameData: GameData = _ // keep a reference of currentGameData in Score

  def calculateScore(): Unit = {
    seasonalScore = (currentMoneyScore + currentWaterScore + currentFodderScore + seasonCountScore + cropsHarvestedScore
      + animalsMaintainedScore + animalProduceScore + plotsDevelopedScore + itemsSoldScore + itemsConvertedScore)
    totalScore += seasonalScore
  }

  def obtainGameDataScores(): Unit = {
    currentMoneyScore = currentGameData.money.value * 10
    currentWaterScore = currentGameData.water.value * 10
    currentFodderScore = currentGameData.fodder.value * 10
    seasonCountScore = currentGameData.seasonCount * 1000
    cropsHarvestedScore = currentGameData.totalCropsHarvested * 500
    animalsMaintainedScore = currentGameData.totalAnimalsMaintainedPerSeason * 200
    animalProduceScore = currentGameData.totalAnimalProduceMade * 500
    plotsDevelopedScore = currentGameData.totalPlotsDeveloped * 1200
    itemsSoldScore = currentGameData.itemsSold * 200
    itemsConvertedScore = currentGameData.itemsConverted * 200
  }

end ScoreData
