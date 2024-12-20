package service.command

import error.FlipCommandException
import persistence.command.Command
import persistence.image.Image
import service.filter.ImageFilter
import service.image.ImageOperation

trait FilterCommandMapper{
  def read(commands: Array[String]): Unit
}

class AsciiFilterCommandMapper(
                            commandParser: AsciiCommandParser,
                            imageOperation: ImageOperation,
                            imageFilter: ImageFilter
                          ) extends FilterCommandMapper(){

  def read(commands: Array[String]): Unit = {
    commandParser.parse(commands)
    val filterCommands = commandParser.filtersCommands()
    imageFilter.addOperation(setFilters(filterCommands))
  }

  private def setFilters(commands: List[(Command, String)])  =
    commands.map{ (command, value) =>
      command match
        case Command.Rotate => (image:Image) => imageOperation.rotate(image,value) :Image
        case Command.Scale => (image: Image) => imageOperation.scale(image,value):Image
        case Command.Invert=> (image: Image) => imageOperation.invert(image) :Image
        case Command.Flip =>
          if(value.length !=1)
            throw FlipCommandException(value)
          (image: Image) => imageOperation.flip(image,value.charAt(0)) :Image
        case Command.Brightness => (image:Image)=> imageOperation.brightness(image, value) :Image
        case Command.Aspect => (image: Image) => imageOperation.fontAspectRatio(image,value): Image
        case _ => throw UnsupportedOperationException("Unsupported filter command")
    }.toArray
}
