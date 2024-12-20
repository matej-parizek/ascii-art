import business.creator.AsciiImageCreator
import service.command.{AsciiCommandParser, AsciiCommandParserImp, AsciiFilterCommandMapper}
import service.convert.{BufferedToColorConverterImage, ColorToGrayConverterImage, GrayToAsciiConverterImage}
import service.filter.{ImageFilter, ImageFilterImp}
import service.image.GrayImageOperation
import service.io.{ImageConsoleExporterService, ImageFileExporterService, ImageImportService, ImageImporterService, RandomImageImporterService}


object Main{

def main(args: Array[String]): Unit =
  
  val asciiCommandParserImp = new AsciiCommandParserImp()
  val imageImporter = ImageImportService()
  val randomImporter = RandomImageImporterService()
  val fileExporter = ImageFileExporterService()
  val consoleExporter = ImageConsoleExporterService()
  val colorConverterImage = BufferedToColorConverterImage()
  val grayConverterImage = ColorToGrayConverterImage()
  val asciiConverterImage = GrayToAsciiConverterImage()
  val imageFilter = ImageFilterImp()
  val imageOperation = GrayImageOperation()
  val filterCommandMapper = AsciiFilterCommandMapper(asciiCommandParserImp, imageOperation, imageFilter)
  
  
  val creator = AsciiImageCreator(
    importer = imageImporter,
    randomImporter = randomImporter,
    fileExporter = fileExporter,
    consoleExporter = consoleExporter,
    commandParser =  asciiCommandParserImp,
    colorConverter = colorConverterImage,
    grayConverter = grayConverterImage,
    asciiConverter = asciiConverterImage,
    imageFilter = imageFilter, 
    filterCommandMapper = filterCommandMapper
  )
  
  try creator.create(args)
  catch
    case e: Exception => println(e.getMessage)
    case _ => println("An error occurred")

}