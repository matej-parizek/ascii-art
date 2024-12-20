package service.image

import org.scalatest.funsuite.AnyFunSuite
import persistence.image.GrayImage
import persistence.pixel.ImmutableGrayPixel
import persistence.pixel_grid.PixelGridGray

class ImageOperationTest extends AnyFunSuite {

  val grayImageOperation = new GrayImageOperation

  test("scale should scale the image to 25%") {
    val pixels = List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )
    val image = GrayImage(PixelGridGray(pixels))
    val scaledImage = grayImageOperation.scale(image, "0.25")
    assert(scaledImage.pixelGrid.pixels.length == 1)
    assert(scaledImage.pixelGrid.pixels.head.length == 1)
    assert(scaledImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(0))
  }

  test("scale should scale the image to 400%") {
    val pixels = List(
      List(ImmutableGrayPixel(0))
    )
    val image = GrayImage(PixelGridGray(pixels))
    val scaledImage = grayImageOperation.scale(image, "4")
    assert(scaledImage.pixelGrid.pixels.length == 2)
    assert(scaledImage.pixelGrid.pixels.head.length == 2)
    assert(scaledImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(0))
    assert(scaledImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(0))
    assert(scaledImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(0))
    assert(scaledImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(0))
  }

  test("rotate should rotate the image 90 degrees") {
    val pixels = List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )
    val image = GrayImage(PixelGridGray(pixels))
    val rotatedImage = grayImageOperation.rotate(image, "90")
    assert(rotatedImage.pixelGrid.pixels.length == 2)
    assert(rotatedImage.pixelGrid.pixels.head.length == 2)
    assert(rotatedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(255))
    assert(rotatedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(0))
    assert(rotatedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(64))
    assert(rotatedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(128))
  }

  test("flip should flip the image horizontally") {
    val pixels = List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )
    val image = GrayImage(PixelGridGray(pixels))
    val flippedImage = grayImageOperation.flip(image, 'Y')
    assert(flippedImage.pixelGrid.pixels.length == 2)
    assert(flippedImage.pixelGrid.pixels.head.length == 2)
    assert(flippedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(128))
    assert(flippedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(0))
    assert(flippedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(64))
    assert(flippedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(255))
  }

  test("fontAspectRatio should adjust the aspect ratio of the image") {
    val pixels = List(
      List(ImmutableGrayPixel(0), ImmutableGrayPixel(128)),
      List(ImmutableGrayPixel(255), ImmutableGrayPixel(64))
    )
    val image = GrayImage(PixelGridGray(pixels))
    val adjustedImage = grayImageOperation.fontAspectRatio(image, "1:2")
    assert(adjustedImage.pixelGrid.pixels.length == 4)
    assert(adjustedImage.pixelGrid.pixels.head.length == 2)
    assert(adjustedImage.pixelGrid.pixels.head.head == ImmutableGrayPixel(0))
    assert(adjustedImage.pixelGrid.pixels.head(1) == ImmutableGrayPixel(128))
    assert(adjustedImage.pixelGrid.pixels(1).head == ImmutableGrayPixel(0))
    assert(adjustedImage.pixelGrid.pixels(1)(1) == ImmutableGrayPixel(128))
    assert(adjustedImage.pixelGrid.pixels(2).head == ImmutableGrayPixel(255))
    assert(adjustedImage.pixelGrid.pixels(2)(1) == ImmutableGrayPixel(64))
    assert(adjustedImage.pixelGrid.pixels(3).head == ImmutableGrayPixel(255))
    assert(adjustedImage.pixelGrid.pixels(3)(1) == ImmutableGrayPixel(64))
  }
}