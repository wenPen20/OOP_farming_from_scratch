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
  
  var starRating: Int = -1

  def calculateTotalScore(): Unit = {
    totalScore = (currentMoneyScore + currentWaterScore + currentFodderScore + seasonCountScore + cropsHarvestedScore
      + animalsMaintainedScore + animalProduceScore + plotsDevelopedScore + itemsSoldScore + itemsConvertedScore)
  }

  def obtainGameDataScores(): Unit = {
    currentMoneyScore += CurrentGameData.money.value * 10
    currentWaterScore += CurrentGameData.water.value * 10
    currentFodderScore += CurrentGameData.fodder.value * 10
    seasonCountScore += CurrentGameData.seasonCount * 1000
    cropsHarvestedScore += CurrentGameData.totalCropsHarvested * 500
    animalsMaintainedScore += CurrentGameData.totalAnimalsMaintainedPerSeason * 200
    animalProduceScore += CurrentGameData.totalAnimalProduceMade * 500
    plotsDevelopedScore += CurrentGameData.totalPlotsDeveloped * 1200
    itemsSoldScore += CurrentGameData.itemsSold * 200
    itemsConvertedScore += CurrentGameData.itemsConverted * 200
  }

  def obtainSeasonalScore(): Unit = {
    seasonalScore = (CurrentGameData.money.value * 10) + (CurrentGameData.water.value * 10) + (CurrentGameData.fodder.value * 10)
      + (CurrentGameData.seasonCount * 1000) + (CurrentGameData.totalCropsHarvested * 500) + (CurrentGameData.totalAnimalsMaintainedPerSeason * 200)
      + (CurrentGameData.totalAnimalProduceMade * 500) + (CurrentGameData.totalPlotsDeveloped * 1200) + (CurrentGameData.itemsSold * 200)
      + (CurrentGameData.itemsConverted * 200)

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
    s"Current Season: ${CurrentGameData.seasonCount} \n\n" +
    s"Cumulative Crops Harvested: ${CurrentGameData.totalCropsHarvested} \n" +
    s"Cumulative Animal Products Made: ${CurrentGameData.totalAnimalProduceMade} \n" +
    s"Plots Developed: ${CurrentGameData.totalPlotsDeveloped} \n" +
    s"Total Items Sold: ${CurrentGameData.itemsSold} \n" +
    s"Total Items Converted: ${CurrentGameData.itemsConverted} \n\n" +
    s"Next Season: ${CurrentGameData.season.value}"
  }

end Score
