package service.filter

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import persistence.image.{Image, ColorImage, GrayImage, AsciiImage}
import persistence.pixel_grid.{PixelGridColor, PixelGridGray, PixelGridAscii}
import persistence.pixel.{ImmutableColorPixel, ImmutableGrayPixel, ImmutableAsciiPixel}

class ImageFilterTest extends AnyFunSuite with Matchers {

  test("ImageFilterImp should apply single filter operation") {
    val filter = new ImageFilterImp
    val image = ColorImage(PixelGridColor(List(List(ImmutableColorPixel(255, 0, 0)))))
    val filteredImage = GrayImage(PixelGridGray(List(List(ImmutableGrayPixel(76)))))

    filter.addOperation(_ => filteredImage)
    filter.filter(image) shouldBe filteredImage
  }

  test("ImageFilterImp should apply multiple filter operations in sequence") {
    val filter = new ImageFilterImp
    val image = ColorImage(PixelGridColor(List(List(ImmutableColorPixel(255, 0, 0)))))
    val intermediateImage = GrayImage(PixelGridGray(List(List(ImmutableGrayPixel(76)))))
    val finalImage = AsciiImage(PixelGridAscii(List(List(ImmutableAsciiPixel('@')))))

    filter.addOperation(_ => intermediateImage)
    filter.addOperation(_ => finalImage)
    filter.filter(image) shouldBe finalImage
  }

  test("ImageFilterImp should handle no filter operations") {
    val filter = new ImageFilterImp
    val image = ColorImage(PixelGridColor(List(List(ImmutableColorPixel(255, 0, 0)))))

    filter.filter(image) shouldBe image
  }

  test("ImageFilterImp should add multiple filter operations at once") {
    val filter = new ImageFilterImp
    val image = ColorImage(PixelGridColor(List(List(ImmutableColorPixel(255, 0, 0)))))
    val intermediateImage = GrayImage(PixelGridGray(List(List(ImmutableGrayPixel(76)))))
    val finalImage = AsciiImage(PixelGridAscii(List(List(ImmutableAsciiPixel('@')))))

    filter.addOperation(Array((_:Image) => intermediateImage, (_:Image)=> finalImage):Array[Image => Image])
    filter.filter(image) shouldBe finalImage
  }
}