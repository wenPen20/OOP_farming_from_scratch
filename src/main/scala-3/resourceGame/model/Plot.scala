package resourceGame.model

import javafx.scene.control.ComboBox
import scalafx.scene.image.ImageView

abstract class Plot(val id: Int, var imageView: ImageView, var isDeveloped: Boolean, val unlockCost: Int):

end Plot

class BuildingPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int)
  extends Plot(_id, _imageView, _isDeveloped, _unlockCost):

end BuildingPlot

abstract class ContainerPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int, var comboBox: ComboBox[ComboBoxItem], var currentContain: ComboBoxItem)
  extends Plot(_id, _imageView, _isDeveloped, _unlockCost):

end ContainerPlot

class FarmPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int, _comboBox: ComboBox[ComboBoxItem], _currentContain: ComboBoxItem) 
  extends ContainerPlot(_id, _imageView, _isDeveloped, _unlockCost, _comboBox, _currentContain)

end FarmPlot

class AnimalPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int, _comboBox: ComboBox[ComboBoxItem], _currentContain: ComboBoxItem)
  extends ContainerPlot(_id, _imageView, _isDeveloped, _unlockCost, _comboBox, _currentContain)

end AnimalPlot
