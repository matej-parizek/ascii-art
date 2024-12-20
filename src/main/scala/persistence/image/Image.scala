package persistence.image

import persistence.pixel.ImmutablePixel
import persistence.pixel_grid.{PixelGrid, PixelGridAscii, PixelGridColor, PixelGridGray}

/**
 * A trait representing an image with a pixel grid.
 */
trait Image {
  /**
   * The pixel grid of the image.
   *
   * @return The pixel grid.
   */
  def pixelGrid: PixelGrid[? <: ImmutablePixel[?]]
}

/**
 * Companion object for the Image trait.
 */
object Image {
  /**
   * Creates an Image instance based on the type of the provided pixel grid.
   *
   * @param pixelGrid The pixel grid.
   * @tparam U The type of the pixel grid.
   * @return The corresponding Image instance.
   * @throws UnsupportedOperationException if the pixel grid type is not supported.
   */
  def apply[U <: PixelGrid[?]](pixelGrid: U): Image = pixelGrid match {
    case color: PixelGridColor => ColorImage(color)
    case gray: PixelGridGray => GrayImage(gray)
    case ascii: PixelGridAscii => AsciiImage(ascii)
    case _ => throw UnsupportedOperationException()
  }
}

/**
 * A case class representing a color image.
 *
 * @param pixelGrid The pixel grid of the color image.
 */
case class ColorImage(pixelGrid: PixelGridColor) extends Image

/**
 * A case class representing a grayscale image.
 *
 * @param pixelGrid The pixel grid of the grayscale image.
 */
case class GrayImage(pixelGrid: PixelGridGray) extends Image

/**
 * A case class representing an ASCII image.
 *
 * @param pixelGrid The pixel grid of the ASCII image.
 */
case class AsciiImage(pixelGrid: PixelGridAscii) extends Image