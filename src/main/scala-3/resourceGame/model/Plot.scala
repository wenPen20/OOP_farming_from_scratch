package resourceGame.model

import javafx.scene.control.ComboBox
import scalafx.scene.image.ImageView

abstract class Plot(val id: Int, val imageView: ImageView, val isDeveloped: Boolean):

end Plot

class BuildingPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean)
  extends Plot(_id, _imageView, _isDeveloped):

end BuildingPlot

class ContainerPlot(_id: Int, _imageView: ImageView, _isDeveloped: Boolean, val comboBox: ComboBox[String], val isContain: Boolean)
  extends Plot(_id, _imageView, _isDeveloped):

end ContainerPlot

