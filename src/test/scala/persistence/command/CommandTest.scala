package persistence.command

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class CommandTest extends AnyFunSuite with Matchers {

  test("fromCommand should return the correct Command instance for a valid command string") {
    Command.fromCommand("--image-random") shouldBe Command.ImageRandom
    Command.fromCommand("--rotate") shouldBe Command.Rotate
    Command.fromCommand("--output-console") shouldBe Command.OutputConsole
  }

  test("fromCommand should throw UnsupportedClassVersionError for an invalid command string") {
    an[UnsupportedOperationException] should be thrownBy Command.fromCommand("--invalid-command")
  }

  test("CommandType objects should be singleton") {
    FilterCommand shouldBe theSameInstanceAs(FilterCommand)
    OutputCommand shouldBe theSameInstanceAs(OutputCommand)
    InputCommand shouldBe theSameInstanceAs(InputCommand)
    AsciiCommand shouldBe theSameInstanceAs(AsciiCommand)
  }
}