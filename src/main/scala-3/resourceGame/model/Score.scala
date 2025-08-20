package resourceGame.model

class Score():
  var totalScore: Int = 0
  var seasonalScore: Int = 0

  private var currentMoneyScore: Int = 0
  private var currentWaterScore: Int = 0
  private var currentFodderScore: Int = 0
  private var seasonCountScore: Int = 0
  private var cropsHarvestedScore: Int = 0
  private var animalsMaintainedScore: Int = 0
  private var animalProduceScore: Int = 0
  private var plotsDevelopedScore: Int = 0
  private var itemsSoldScore: Int = 0
  private var itemsConvertedScore: Int = 0

  var currentGameData: GameData = _ // keep a reference of currentGameData in Score
  
  var starRating: Int = -1

  def calculateTotalScore(): Unit = {
    totalScore = (currentMoneyScore + currentWaterScore + currentFodderScore + seasonCountScore + cropsHarvestedScore
      + animalsMaintainedScore + animalProduceScore + plotsDevelopedScore + itemsSoldScore + itemsConvertedScore)
  }

  def obtainGameDataScores(): Unit = {
    currentMoneyScore += currentGameData.money.value * 10
    currentWaterScore += currentGameData.water.value * 10
    currentFodderScore += currentGameData.fodder.value * 10
    seasonCountScore += currentGameData.seasonCount * 1000
    cropsHarvestedScore += currentGameData.totalCropsHarvested * 500
    animalsMaintainedScore += currentGameData.totalAnimalsMaintainedPerSeason * 200
    animalProduceScore += currentGameData.totalAnimalProduceMade * 500
    plotsDevelopedScore += currentGameData.totalPlotsDeveloped * 1200
    itemsSoldScore += currentGameData.itemsSold * 200
    itemsConvertedScore += currentGameData.itemsConverted * 200
  }

  def obtainSeasonalScore(): Unit = {
    seasonalScore = (currentGameData.money.value * 10) + (currentGameData.water.value * 10) + (currentGameData.fodder.value * 10)
      + (currentGameData.seasonCount * 1000) + (currentGameData.totalCropsHarvested * 500) + (currentGameData.totalAnimalsMaintainedPerSeason * 200)
      + (currentGameData.totalAnimalProduceMade * 500) + (currentGameData.totalPlotsDeveloped * 1200) + (currentGameData.itemsSold * 200)
      + (currentGameData.itemsConverted * 200)

  }

  def handleRating(): Unit = {
    if totalScore > 1000000 then {
      starRating = 5
    }
    else if totalScore > 500000 then {
      starRating = 4
    }
    else if totalScore > 300000 then {
      starRating = 3
    }
    else if totalScore > 100000 then {
      starRating = 2
    }
    else {
      starRating = 1
    }
  }

  override def toString: String = // toString for testing
    s"Total Score: $totalScore \n" +
    s"Seasonal Score: $seasonalScore \n" +
    s"Current Money Score: $currentMoneyScore \n" +
    s"Current Water Score: $currentWaterScore \n" +
    s"Current Fodder Score: $currentFodderScore \n" +
    s"Season Count Score: $seasonCountScore \n" +
    s"Crops Harvested Score: $cropsHarvestedScore \n" +
    s"Animals Maintained Score: $animalsMaintainedScore \n" +
    s"Animal Produce Score: $animalProduceScore \n" +
    s"Plots Developed Score: $plotsDevelopedScore \n" +
    s"Items Sold Score: $itemsSoldScore \n" +
    s"Items Converted Score: $itemsConvertedScore \n"

  def toResultString: String = // String needed in results screen
    s"Money: $currentMoneyScore \n" +
    s"Water: $currentWaterScore \n" +
    s"Fodder: $currentFodderScore \n" +
    s"Seasons Passed: $seasonCountScore \n" +
    s"Crops Harvested: $cropsHarvestedScore \n" +
    s"Animals Maintained: $animalsMaintainedScore \n" +
    s"Animal Produce Made: $animalProduceScore \n" +
    s"Plots Developed: $plotsDevelopedScore \n" +
    s"Items Sold: $itemsSoldScore \n" +
    s"Items Converted: $itemsConvertedScore \n"

  def toSeasonSummaryString: String = {
    s"Current Season: ${currentGameData.seasonCount} \n\n" +
    s"Cumulative Crops Harvested: ${currentGameData.totalCropsHarvested} \n" +
    s"Cumulative Animal Products Made: ${currentGameData.totalAnimalProduceMade} \n" +
    s"Plots Developed: ${currentGameData.totalPlotsDeveloped} \n" +
    s"Total Items Sold: ${currentGameData.itemsSold} \n" +
    s"Total Items Converted: ${currentGameData.itemsConverted} \n\n" +
    s"Next Season: ${currentGameData.season.value}"
  }

end Score
