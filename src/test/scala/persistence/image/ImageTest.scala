package persistence.image

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import org.scalatestplus.mockito.MockitoSugar.mock
import persistence.pixel.ImmutablePixel
import persistence.pixel_grid.{PixelGrid, PixelGridAscii, PixelGridColor, PixelGridGray}

class ImageTest extends AnyFunSuite with Matchers {

  test("apply should return ColorImage for PixelGridColor") {
    val pixelGridColor = mock[PixelGridColor]
    val image = Image(pixelGridColor)
    image shouldBe a[ColorImage]
  }

  test("apply should return GrayImage for PixelGridGray") {
    val pixelGridGray = mock[PixelGridGray]
    val image = Image(pixelGridGray)
    image shouldBe a[GrayImage]
  }

  test("apply should return AsciiImage for PixelGridAscii") {
    val pixelGridAscii = mock[PixelGridAscii]
    val image = Image(pixelGridAscii)
    image shouldBe a[AsciiImage]
  }

  test("apply should throw UnsupportedOperationException for unsupported PixelGrid type") {
    val unsupportedPixelGrid = mock[PixelGrid[ImmutablePixel[?]]]
    an[UnsupportedOperationException] should be thrownBy Image(unsupportedPixelGrid)
  }
}