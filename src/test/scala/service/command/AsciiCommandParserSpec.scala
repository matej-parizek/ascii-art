package service.command

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import org.scalatestplus.mockito.MockitoSugar
import persistence.command.Command

class AsciiCommandParserSpec extends AnyFlatSpec with Matchers with MockitoSugar {

  "AsciiCommandParser" should "parse input commands correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--image", "file.png"))

    parser.inputCommands() should contain theSameElementsAs List((Command.Image, "file.png"))
  }

  it should "parse ASCII commands correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--table", "asciiArt"))

    parser.asciiCommands() should contain theSameElementsAs List((Command.Table, "asciiArt"))
  }

  it should "parse filter commands correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--scale", "4"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Scale, "4"))
  }

  it should "parse output commands correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--output-file", "output.txt"))

    parser.outputCommands() should contain theSameElementsAs List((Command.OutputFile, "output.txt"))
  }

  it should "handle multiple commands correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--image", "file.png", "--table", "asciiArt", "--scale", "4", "--output-file", "output.txt"))

    parser.inputCommands() should contain theSameElementsAs List((Command.Image, "file.png"))
    parser.asciiCommands() should contain theSameElementsAs List((Command.Table, "asciiArt"))
    parser.filtersCommands() should contain theSameElementsAs List((Command.Scale, "4"))
    parser.outputCommands() should contain theSameElementsAs List((Command.OutputFile, "output.txt"))
  }

  it should "handle empty input correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array.empty)

    parser.inputCommands() shouldBe empty
    parser.asciiCommands() shouldBe empty
    parser.filtersCommands() shouldBe empty
    parser.outputCommands() shouldBe empty
  }

  it should "handle unknown commands correctly" in {
  val parser = new AsciiCommandParserImp
  an [UnsupportedOperationException] should be thrownBy {
    parser.parse(Array("--unknown", "value"))
    }
  }

  it should "parse rotate command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--rotate", "90"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Rotate, "90"))
  }

  it should "parse invert command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--invert"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Invert, "true"))
  }

  it should "parse flip command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--flip", "horizontal"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Flip, "horizontal"))
  }

  it should "parse brightness command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--brightness", "50"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Brightness, "50"))
  }

  it should "parse aspect ratio command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--font-aspect-ratio", "1.5"))

    parser.filtersCommands() should contain theSameElementsAs List((Command.Aspect, "1.5"))
  }

  it should "parse image random command correctly" in {
    
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--image-random"))

    parser.inputCommands() should contain theSameElementsAs List((Command.ImageRandom, "true"))
  }

  it should "parse custom table command correctly" in {
    val parser = new AsciiCommandParserImp
    parser.parse(Array("--custom-table", "customTable"))

    parser.asciiCommands() should contain theSameElementsAs List((Command.CustomTable, "customTable"))
  }

  it should "throw UnsupportedOperationException for unknown command" in {
    val parser = new AsciiCommandParserImp
    an[UnsupportedOperationException] should be thrownBy {
      parser.parse(Array("--unknown-command", "value"))
    }
  }
}