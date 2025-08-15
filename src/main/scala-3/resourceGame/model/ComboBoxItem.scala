package resourceGame.model

// Traits
trait ComboBoxItem():
  val name: String
  val firstCost: Int

  // identify based on name instead of reference, modified from ChatGPT
  override def equals(obj: Any): Boolean = obj match {
    case secondItem: ComboBoxItem => this.name == secondItem.name
    case _ => false
  }

  override def hashCode(): Int = name.hashCode()

  override def toString: String = name

end ComboBoxItem

trait Sellable():

end Sellable

// empty ComboBox item, suggested by ChatGPT
case class EmptyItem() extends ComboBoxItem:
  val name: String = "Empty"
  val firstCost: Int = 0
  
end EmptyItem

// Abstract Classes
abstract class Crop() extends ComboBoxItem, Sellable:
  override val name: String
  override val firstCost: Int
  val waterCost: Int
  val normalReturn: Int
  val bestSeason: String
  val bestSeasonBonus: Int
  val fodderValue: Int = 30

  def returns(currentSeason: String): Int =
    if currentSeason == bestSeason then {
      val returnVal = normalReturn + bestSeasonBonus
      returnVal
    }
    else
      normalReturn

end Crop

abstract class SeasonalCrop() extends Crop:
  val firstCost: Int = 70
  val waterCost: Int = 20
  val normalReturn: Int = 100
  val bestSeasonBonus: Int = 50
  
end SeasonalCrop

abstract class Animal() extends ComboBoxItem:
  override val name: String
  override val firstCost: Int
  val waterCost: Int
  val fodderCost: Int
  val sellValue: Int
  val produce: Produce

end Animal

abstract class Produce() extends Sellable:
  val name: String
  val returns: Int

  // identify based on name instead of reference, modified from ChatGPT
  override def equals(obj: Any): Boolean = obj match {
    case secondItem: Produce => this.name == secondItem.name
    case _ => false
  }

  override def hashCode(): Int = name.hashCode()

  override def toString: String = name

end Produce

// Concrete Classes
class Wheat extends Crop():
  val name: String = "Wheat"
  val firstCost: Int = 50
  val waterCost: Int = 10
  val normalReturn: Int = 90
  val bestSeason: String = "None"
  val bestSeasonBonus: Int = 0

end Wheat

class Lettuce extends SeasonalCrop():
  val name: String = "Lettuce"
  val bestSeason: String = "Spring"

end Lettuce

class Turnip extends SeasonalCrop():
  val name: String = "Turnip"
  val bestSeason: String = "Summer"

end Turnip

class Tomato extends SeasonalCrop():
  val name: String = "Tomato"
  val bestSeason: String = "Autumn"

end Tomato

class Bean extends SeasonalCrop():
  val name: String = "Bean"
  val bestSeason: String = "Winter"

end Bean

class Egg extends Produce():
  val name: String = "Egg"
  val returns: Int = 200
  
end Egg

class Milk extends Produce():
  val name: String = "Milk"
  val returns: Int = 400
  
end Milk

class Chicken extends Animal():
  val name: String = "Chicken"
  val firstCost: Int = 150
  val waterCost: Int = 10
  val fodderCost: Int = 10
  val sellValue: Int = 100
  val produce: Produce = Egg()

end Chicken

class Cow extends Animal():
  val name: String = "Cow"
  val firstCost: Int = 300
  val waterCost: Int = 20
  val fodderCost: Int = 20
  val sellValue: Int = 200
  val produce: Produce = Milk()

end Cow

