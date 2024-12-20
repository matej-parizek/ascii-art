package business.creator

import error.ImportException
import persistence.ascii.{AsciiCharTable, AsciiCharTableOption, LinearAsciiTable}
import persistence.command.Command
import persistence.image.{AsciiImage, GrayImage}
import service.command.{AsciiCommandParser, FilterCommandMapper}
import service.convert.{BufferedToColorConverterImage, ColorToGrayConverterImage, GrayToAsciiConverterImage}
import service.filter.ImageFilter
import service.io.{ImageConsoleExporterService, ImageFileExporterService, ImageImporterService, RandomImageImporterService}

import java.awt.image.BufferedImage
import java.nio.file.Path

trait Creator {
  def create(array: Array[String]): Unit
}

class AsciiImageCreator(
    importer: ImageImporterService,
    randomImporter: RandomImageImporterService,
    fileExporter: ImageFileExporterService,
    consoleExporter: ImageConsoleExporterService,
    commandParser: AsciiCommandParser,
    colorConverter: BufferedToColorConverterImage,
    grayConverter: ColorToGrayConverterImage,
    asciiConverter: GrayToAsciiConverterImage,
    imageFilter: ImageFilter,
    filterCommandMapper: FilterCommandMapper
                       ) extends Creator {
  def create(args: Array[String]): Unit = {
    commandParser.parse(args)
    filterCommandMapper.read(args)
    val image = importFile()
    val asciiImage = convert(image)
    val outputs = commandParser.outputCommands()
    outputs.foreach {(outCommand, value) =>
      outCommand match
        case Command.OutputFile => fileExporter.save(asciiImage, value)
        case Command.OutputConsole => consoleExporter.save(asciiImage)
        case _ => throw UnsupportedOperationException()
    }

  }


  private def convert(image: BufferedImage): AsciiImage = {
    val colorImage = colorConverter.convert(image)
    val grayImage = grayConverter.convert(colorImage)
    val result = imageFilter.filter(grayImage)
    val table = asciiTable()
    asciiConverter.convert(result, table)
  }

  private def importFile(): BufferedImage = {
    val inputs = commandParser.inputCommands()
    if (inputs.length != 1)
      throw ImportException("--image or --image-random")
    val (command, value) = inputs.head
    command match
      case Command.Image => importer.load(value)
      case Command.ImageRandom => randomImporter.load(Path.of("src","main","resources").toAbsolutePath.toString)
      case _ => throw UnsupportedOperationException()
  }

  private def asciiTable(): AsciiCharTable = {
    val asciiCommands = commandParser.asciiCommands()
    if(asciiCommands.isEmpty)
      return AsciiCharTableOption.DefaultLinear.table
    if (asciiCommands.length > 1)
        throw ImportException("--table or --custom-table")
    val (command, value) = asciiCommands.head
    command match
      case Command.Table => AsciiCharTableOption.fromName(value).table
      case Command.CustomTable => LinearAsciiTable(value.toCharArray)
      case _ => throw UnsupportedOperationException()
  }
}

