package resourceGame.model

import scalafx.beans.property.{ObjectProperty, StringProperty}

abstract class GameData():
  var money: ObjectProperty[Int]
  var water: ObjectProperty[Int]
  var fodder: ObjectProperty[Int]
  var season: StringProperty
  var score: ObjectProperty[Int]
  var plotData: List[Plot] // stores the plot data
  var currentCrops: List[Crop] // stores the crops harvested this season (planted previous season)

  def copyData(template: GameData): Unit = {
    this.money.set(template.money.value)
    this.water.set(template.water.value)
    this.fodder.set(template.fodder.value)
    this.season.set(template.season.value)
    this.score.set(template.score.value)
    this.plotData = template.plotData
    this.currentCrops = template.currentCrops
  }

end GameData

object NormalNewGameData extends GameData:
  var money: ObjectProperty[Int] = ObjectProperty[Int](1000)
  var water: ObjectProperty[Int] = ObjectProperty[Int](100)
  var fodder: ObjectProperty[Int] = ObjectProperty[Int](100)
  var season: StringProperty = StringProperty("Summer")
  var score: ObjectProperty[Int] = ObjectProperty[Int](0)
  var plotData: List[Plot] = _
  var currentCrops: List[Crop] = _
  var quota: List[Int] = List[Int](0, 500, 1000, 1500)

end NormalNewGameData

object CurrentGameData extends GameData:
  var money: ObjectProperty[Int] = ObjectProperty[Int](0)
  var water: ObjectProperty[Int] = ObjectProperty[Int](0)
  var fodder: ObjectProperty[Int] = ObjectProperty[Int](0)
  var season: StringProperty = StringProperty("")
  var score: ObjectProperty[Int] = ObjectProperty[Int](0)
  var plotData: List[Plot] = _
  var currentCrops: List[Crop] = _
  var quota: List[Int] = _

end CurrentGameData

// TODO:
// save configurations of normal difficulty
// save configurations of each season label

