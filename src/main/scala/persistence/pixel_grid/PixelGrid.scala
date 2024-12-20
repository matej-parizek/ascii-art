package persistence.pixel_grid

import error.EmptyImageException
import persistence.pixel.{ImmutableAsciiPixel, ImmutableColorPixel, ImmutableGrayPixel, ImmutablePixel}

/**
 * A trait representing a grid of pixels.
 *
 * @tparam T the type of the pixel, which must be a subtype of ImmutablePixel
 * @param pixels the 2D list of pixels
 */
trait PixelGrid[+T <: ImmutablePixel[?]](val pixels: List[List[T]]) {

  /**
   * Gets the height of the pixel grid.
   *
   * @return the number of rows in the grid
   */
  def height: Int = pixels.length

  /**
   * Gets the width of the pixel grid.
   *
   * @return the number of columns in the grid, or 0 if the grid is empty
   */
  def width: Int = if (pixels.isEmpty) 0 else pixels.head.length
}

/**
 * Companion object for the PixelGrid trait.
 */
object PixelGrid {

  /**
   * Factory method to create a PixelGrid instance based on the type of pixels.
   *
   * @param pixels the 2D list of pixels
   * @tparam U the type of the pixel, which must be a subtype of ImmutablePixel
   * @return a PixelGrid instance of the appropriate subtype
   * @throws EmptyImageException if the pixel list is empty or the first row is empty
   * @throws UnsupportedOperationException if the pixel type is unsupported
   */
  def apply[U <: ImmutablePixel[?]](pixels: List[List[U]]): PixelGrid[ImmutablePixel[?]] = {
    if (pixels.isEmpty || pixels.head.isEmpty)
      throw EmptyImageException()
    pixels.head.head match {
      case _: ImmutableColorPixel => PixelGridColor(pixels.asInstanceOf[List[List[ImmutableColorPixel]]])
      case _: ImmutableGrayPixel => PixelGridGray(pixels.asInstanceOf[List[List[ImmutableGrayPixel]]])
      case _: ImmutableAsciiPixel => PixelGridAscii(pixels.asInstanceOf[List[List[ImmutableAsciiPixel]]])
      case _ => throw UnsupportedOperationException()
    }
  }
}

/**
 * A case class representing a grid of color pixels.
 *
 * @param list the 2D list of color pixels
 */
case class PixelGridColor(list: List[List[ImmutableColorPixel]]) extends PixelGrid(list)

/**
 * A case class representing a grid of grayscale pixels.
 *
 * @param list the 2D list of grayscale pixels
 */
case class PixelGridGray(list: List[List[ImmutableGrayPixel]]) extends PixelGrid(list)

/**
 * A case class representing a grid of ASCII pixels.
 *
 * @param list the 2D list of ASCII pixels
 */
case class PixelGridAscii(list: List[List[ImmutableAsciiPixel]]) extends PixelGrid(list)