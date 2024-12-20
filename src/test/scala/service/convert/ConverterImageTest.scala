package service.convert

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import java.awt.image.BufferedImage
import persistence.pixel.{ImmutableColorPixel, ImmutableGrayPixel}
import persistence.pixel_grid.{PixelGridColor, PixelGridGray}
import persistence.image.{ColorImage, GrayImage}
import persistence.ascii.LinearAsciiTable

class ConverterImageTest extends AnyFunSuite with Matchers {

  test("BufferedToColorConverterImage should convert BufferedImage to ColorImage") {
    val bufferedImage = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB)
    bufferedImage.setRGB(0, 0, 0xff0000) // Red
    bufferedImage.setRGB(1, 0, 0x00ff00) // Green
    bufferedImage.setRGB(0, 1, 0x0000ff) // Blue
    bufferedImage.setRGB(1, 1, 0xffffff) // White

    val converter = new BufferedToColorConverterImage
    val colorImage = converter.convert(bufferedImage)

    colorImage.pixelGrid.pixels shouldBe List(
      List(ImmutableColorPixel(255, 0, 0), ImmutableColorPixel(0, 255, 0)),
      List(ImmutableColorPixel(0, 0, 255), ImmutableColorPixel(255, 255, 255))
    )
  }

  test("ColorToGrayConverterImage should convert ColorImage to GrayImage") {
    val colorImage = ColorImage(PixelGridColor(List(
      List(ImmutableColorPixel(255, 0, 0), ImmutableColorPixel(0, 255, 0)),
      List(ImmutableColorPixel(0, 0, 255), ImmutableColorPixel(255, 255, 255))
    )))

    val converter = new ColorToGrayConverterImage
    val grayImage = converter.convert(colorImage)

    grayImage.pixelGrid.pixels shouldBe List(
      List(ImmutableGrayPixel(76), ImmutableGrayPixel(149)),
      List(ImmutableGrayPixel(29), ImmutableGrayPixel(255))
    )
  }

  test("GrayToAsciiConverterImage should convert GrayImage to AsciiImage using default table") {
    val grayImage = GrayImage(PixelGridGray(List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )))

    val converter = new GrayToAsciiConverterImage
    val asciiImage = converter.convert(grayImage)

    asciiImage.pixelGrid.pixels.flatten.map(_.getPixel) should contain allOf ('@', '<', ' ', '$')
  }

  test("GrayToAsciiConverterImage should convert GrayImage to AsciiImage using custom table") {
    val grayImage = GrayImage(PixelGridGray(List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )))
    val customTable = LinearAsciiTable(Array('A', 'B', 'C'))

    val converter = new GrayToAsciiConverterImage
    val asciiImage = converter.convert(grayImage, customTable)

    asciiImage.pixelGrid.pixels.flatten.map(_.getPixel) should contain allOf ('A', 'B', 'C')
  }

  test("GrayToAsciiConverterImage should throw RuntimeException for invalid pixel value") {
    val grayImage = GrayImage(PixelGridGray(List(
      List(ImmutableGrayPixel(256))
    )))

    val converter = new GrayToAsciiConverterImage
    an[RuntimeException] should be thrownBy converter.convert(grayImage)
  }

  test("ColorToGrayConverterImage should handle empty ColorImage") {
    val colorImage = ColorImage(PixelGridColor(List()))

    val converter = new ColorToGrayConverterImage
    val grayImage = converter.convert(colorImage)

    grayImage.pixelGrid.pixels shouldBe empty
  }

  test("GrayToAsciiConverterImage should handle empty GrayImage") {
    val grayImage = GrayImage(PixelGridGray(List()))

    val converter = new GrayToAsciiConverterImage
    val asciiImage = converter.convert(grayImage)

    asciiImage.pixelGrid.pixels shouldBe empty
  }

  test("GrayToAsciiConverterImage should handle GrayImage with all pixels having the same value") {
    val grayImage = GrayImage(PixelGridGray(List(
      List(ImmutableGrayPixel(128), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(128), ImmutableGrayPixel(128))
    )))

    val converter = new GrayToAsciiConverterImage
    val asciiImage = converter.convert(grayImage)

    asciiImage.pixelGrid.pixels.flatten.map(_.getPixel).toSet shouldBe Set('<')
  }
}