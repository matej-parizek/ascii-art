package service.image

import persistence.image.{GrayImage, Image}
import persistence.measurement.Brightness
import persistence.pixel.ImmutableGrayPixel
import persistence.pixel_grid.PixelGridGray

/**
 * A class that provides operations for grayscale images.
 */
class GrayImageOperation extends ImageOperation {

  /**
   * Inverts the colors of a grayscale image.
   *
   * @param image The image to be inverted.
   * @return A new GrayImage with inverted colors.
   */
  override def invert(image: Image): GrayImage =
    GrayImage(PixelGridGray(
      image.asInstanceOf[GrayImage].pixelGrid.pixels.map(it => it.map(value => ImmutableGrayPixel(255 - value.luma)))
    )
  )

  /**
   * Adjusts the brightness of a grayscale image.
   *
   * @param image The image to be adjusted.
   * @param bright The brightness adjustment value as a string.
   * @return A new GrayImage with adjusted brightness.
   */
  override def brightness(image: Image, bright: String): GrayImage = {
    val brightness = Brightness(bright)
    val img = image.asInstanceOf[GrayImage]
    val value = brightness.lum
    val adjustedPixels = img.pixelGrid.pixels.map { row =>
      row.map { pixel =>
        val newValue = pixel.luma + value
        val clampedValue = math.max(0, math.min(255, newValue))
        ImmutableGrayPixel(clampedValue)
      }
    }
    GrayImage(PixelGridGray(adjustedPixels))
  }
}