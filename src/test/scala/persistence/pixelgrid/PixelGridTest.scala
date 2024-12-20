package persistence.pixelgrid

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import error.EmptyImageException
import persistence.pixel.{ImmutableAsciiPixel, ImmutableColorPixel, ImmutableGrayPixel, ImmutablePixel}
import persistence.pixel_grid.{PixelGrid, PixelGridAscii, PixelGridColor, PixelGridGray}


class PixelGridTest extends AnyFunSuite with Matchers {

  test("height should return correct number of rows") {
    val grid = PixelGridColor(List.fill(3, 2)(ImmutableColorPixel(0, 0, 0)))
    grid.height shouldBe 3
  }

  test("width should return correct number of columns") {
    val grid = PixelGridColor(List.fill(3, 2)(ImmutableColorPixel(0, 0, 0)))
    grid.width shouldBe 2
  }

  test("width should return 0 for empty grid") {
    val grid = PixelGridColor(List.empty)
    grid.width shouldBe 0
  }

  test("apply should create PixelGridColor for color pixels") {
    val pixels = List.fill(2, 2)(ImmutableColorPixel(0, 0, 0))
    PixelGrid(pixels) shouldBe a[PixelGridColor]
  }

  test("apply should create PixelGridGray for grayscale pixels") {
    val pixels = List.fill(2, 2)(ImmutableGrayPixel(0.5))
    PixelGrid(pixels) shouldBe a[PixelGridGray]
  }

  test("apply should create PixelGridAscii for ASCII pixels") {
    val pixels = List.fill(2, 2)(ImmutableAsciiPixel('A'))
    PixelGrid(pixels) shouldBe a[PixelGridAscii]
  }

  test("apply should throw EmptyImageException for empty pixel list") {
    an[EmptyImageException] should be thrownBy PixelGrid(List.empty)
  }

  test("apply should throw EmptyImageException for empty first row") {
    an[EmptyImageException] should be thrownBy PixelGrid(List(List.empty))
  }

  test("apply should throw UnsupportedOperationException for unsupported pixel type") {
    case class UnsupportedPixel() extends ImmutablePixel[Unit] {
      def getPixel: Unit = ()
      def byte: Byte = 0
    }
    val pixels = List.fill(2, 2)(UnsupportedPixel())
    an[UnsupportedOperationException] should be thrownBy PixelGrid(pixels)
  }
}