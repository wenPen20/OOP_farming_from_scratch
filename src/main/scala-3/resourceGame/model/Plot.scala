package resourceGame.model

import javafx.scene.control.ComboBox
import scalafx.scene.image.ImageView

abstract class Plot(val id: Int, var imageView: ImageView, var isDeveloped: Boolean, val unlockCost: Int):

end Plot

class BuildingPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int)
  extends Plot(_id, _imageView, _isDeveloped, _unlockCost):

end BuildingPlot

class ContainerPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, _unlockCost: Int, val plotType: String, var comboBox: ComboBox[ComboBoxItem],var isContain: Boolean)
  extends Plot(_id, _imageView, _isDeveloped, _unlockCost):

end ContainerPlot

