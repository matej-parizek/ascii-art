package service.image

import org.scalatest.funsuite.AnyFunSuite
import persistence.image.{GrayImage, Image}
import persistence.pixel.ImmutableGrayPixel
import persistence.pixel_grid.PixelGridGray

class GrayImageOperationTest extends AnyFunSuite {

  val grayImageOperation = new GrayImageOperation
  val pixels: List[List[ImmutableGrayPixel]] = List(
    List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
    List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
  )
  test("invert should invert the colors of a grayscale image") {
    val image = GrayImage(PixelGridGray(pixels))
    val invertedImage = grayImageOperation.invert(image)
    assert(invertedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(255))
    assert(invertedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(127))
    assert(invertedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(0))
    assert(invertedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(191))
  }

  test("brightness should increase the brightness of a grayscale image") {
    val image = GrayImage(PixelGridGray(pixels))
    val brightenedImage = grayImageOperation.brightness(image, "50")
    assert(brightenedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(50))
    assert(brightenedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(178))
    assert(brightenedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(255))
    assert(brightenedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(114))
  }

  test("brightness should stay even a value is degree the brightness of a grayscale image") {
    val image = GrayImage(PixelGridGray(pixels))
    val darkenedImage = grayImageOperation.brightness(image, "-50")
    assert(darkenedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(0))
    assert(darkenedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(78))
    assert(darkenedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(205))
    assert(darkenedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(14))
  }

  test("brightness should clamp the brightness values to the valid range") {
    val image = GrayImage(PixelGridGray(pixels))
    val brightenedImage = grayImageOperation.brightness(image, "300")
    assert(brightenedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(255))
    assert(brightenedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(255))
    assert(brightenedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(255))
    assert(brightenedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(255))
  }
}