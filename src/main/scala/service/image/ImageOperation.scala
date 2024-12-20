package service.image

import persistence.image.Image
import persistence.measurement.{Axis, Degrees, Scale}
import persistence.pixel.ImmutablePixel
import persistence.pixel_grid.PixelGrid

/**
 * Trait representing image operations.
 */
trait ImageOperation {

  /**
   * Scales the image by the given scale factor.
   * 
   * @param image The image to be scaled.
   * @param scale The scale factor as a string (e.g., "0.25", "1", "4").
   * @return The scaled image.
   */
  def scale(image: Image, scale: String): Image = {
    val pixels = image.pixelGrid.pixels
    Scale.fromString(scale) match {
      case Scale.S100 =>
        image
      case Scale.S025 =>
        Image(PixelGrid(
          pixels.zipWithIndex.collect {
            case (row, i) if i % 2 == 0 =>
              row.zipWithIndex.collect {
                case (char, j) if j % 2 == 0 => char
              }
          }
        ))
      case Scale.S400 =>
        Image(PixelGrid(
          pixels.flatMap(row =>
            Seq(
              row.flatMap(char => Seq(char, char)),
              row.flatMap(char => Seq(char, char))
            )
          )
        ))
    }
  }

  /**
   * Rotates the image by the given degrees.
   * 
   * @param image The image to be rotated.
   * @param deg The degrees to rotate the image (e.g., "90", "180", "270").
   * @return The rotated image.
   * @throws Exception if the degree value is unsupported.
   */
  def rotate(image: Image, deg: String): Image = Degrees.fromString(deg) match {
    case Degrees.D90 => rotate90(image)
    case Degrees.D180 => rotate180(image)
    case Degrees.D270 => rotate270(image)
    case Degrees.D0 => image
  }

  /**
   * Flips the image along the specified axis.
   * 
   * @param image The image to be flipped.
   * @param axis The axis to flip the image ('X', 'Y', or 'Diagonal').
   * @return The flipped image.
   */
  def flip(image: Image, axis: Char): Image = {
    Axis.fromValue(axis.toLower) match {
      case Axis.X => Image(PixelGrid(image.pixelGrid.pixels.reverse)) // Reverse rows
      case Axis.Y => Image(PixelGrid(image.pixelGrid.pixels.map(_.reverse))) // Reverse each row
      case Axis.Diagonal => Image(PixelGrid(image.pixelGrid.pixels.transpose)) // Transpose matrix
    }
  }

  /**
   * Adjusts the aspect ratio of the image.
   * 
   * @param image The image to be adjusted.
   * @param aspectRatio The new aspect ratio as a string (e.g., "1:2").
   * @return The image with the adjusted aspect ratio.
   * @throws IllegalArgumentException if the aspect ratio format is invalid.
   */
  def fontAspectRatio(image: Image, aspectRatio: String): Image = {
    val Array(x, y) = aspectRatio.split(":").map(_.toIntOption.getOrElse(throw new IllegalArgumentException("Invalid aspect ratio format")))
    val scalingFactor = y.toDouble / x.toDouble

    val scaledPixels = image.pixelGrid.pixels.flatMap { row =>
      List.fill(scalingFactor.ceil.toInt)(row)
    }

    Image(PixelGrid(scaledPixels))
  }

  /**
   * Adjusts the brightness of the image.
   * 
   * @param image The image to be adjusted.
   * @param bright The brightness adjustment value as a string.
   * @return The image with adjusted brightness.
   */
  def brightness(image: Image, bright: String): Image

  /**
   * Inverts the colors of the image.
   * 
   * @param image The image to be inverted.
   * @return The image with inverted colors.
   */
  def invert(image: Image): Image

  /**
   * Rotates the image by 90 degrees.
   * 
   * @param image The image to be rotated.
   * @return The image rotated by 90 degrees.
   */
  private def rotate90(image: Image): Image = Image(
    PixelGrid(image.pixelGrid.pixels.transpose.map(it => it.reverse)))

  /**
   * Rotates the image by 180 degrees.
   * 
   * @param image The image to be rotated.
   * @return The image rotated by 180 degrees.
   */
  private def rotate180(image: Image): Image = Image(
    PixelGrid(image.pixelGrid.pixels.reverse.map(_.reverse)))

  /**
   * Rotates the image by 270 degrees.
   * 
   * @param image The image to be rotated.
   * @return The image rotated by 270 degrees.
   */
  private def rotate270(image: Image): Image = Image(
    PixelGrid(image.pixelGrid.pixels.transpose.reverse))
}