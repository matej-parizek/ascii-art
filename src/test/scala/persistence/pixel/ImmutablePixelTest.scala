package persistence.pixel

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class ImmutablePixelTest extends AnyFunSuite with Matchers {

  test("getPixel should return correct luminance value for ImmutableGrayPixel") {
    val grayPixel = ImmutableGrayPixel(0.5)
    grayPixel.getPixel shouldBe 0.5
  }

  test("byte should return correct byte value for ImmutableGrayPixel") {
    val grayPixel = ImmutableGrayPixel(0.5)
    grayPixel.byte shouldBe 0
  }

  test("getPixel should return correct RGB value for ImmutableColorPixel") {
    val colorPixel = ImmutableColorPixel(255, 128, 64)
    colorPixel.getPixel shouldBe (255, 128, 64)
  }

  test("byte should return correct byte value for ImmutableColorPixel") {
    val colorPixel = ImmutableColorPixel(255, 128, 64)
    colorPixel.byte shouldBe 64
  }

  test("getPixel should return correct ASCII character for ImmutableAsciiPixel") {
    val asciiPixel = ImmutableAsciiPixel('A')
    asciiPixel.getPixel shouldBe 'A'
  }

  test("byte should return correct byte value for ImmutableAsciiPixel") {
    val asciiPixel = ImmutableAsciiPixel('A')
    asciiPixel.byte shouldBe 65
  }
}