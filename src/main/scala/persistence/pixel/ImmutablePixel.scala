package persistence.pixel

/**
 * A trait representing an immutable pixel.
 *
 * @tparam T the type of the pixel
 */
trait ImmutablePixel[T] {

  /**
   * Gets the pixel value.
   *
   * @return the pixel value of type T
   */
  def getPixel: T

  /**
   * Gets the byte representation of the pixel.
   *
   * @return the byte value of the pixel
   */
  def byte: Byte

  /**
   * Returns a string representation of the pixel.
   *
   * @return a string representation of the pixel
   */
  override def toString = s"$getPixel"
}

/**
 * A case class representing an immutable grayscale pixel.
 *
 * @param luma the luminance value of the pixel
 */
case class ImmutableGrayPixel(luma: Double) extends ImmutablePixel[Double] {

  /**
   * Gets the luminance value of the pixel.
   *
   * @return the luminance value of type Double
   */
  override def getPixel: Double = luma

  /**
   * Gets the byte representation of the luminance value.
   *
   * @return the byte value of the luminance
   */
  override def byte: Byte = luma.toByte
}

/**
 * A case class representing an immutable color pixel.
 *
 * @param red the red component of the pixel
 * @param green the green component of the pixel
 * @param blue the blue component of the pixel
 */
case class ImmutableColorPixel(red: Int, green: Int, blue: Int)
    extends ImmutablePixel[(Int, Int, Int)] {

  /**
   * Gets the RGB value of the pixel.
   *
   * @return a tuple containing the red, green, and blue components
   */
  override def getPixel: (Int, Int, Int) = (red, green, blue)

  /**
   * Gets the byte representation of the RGB value.
   *
   * @return the byte value of the RGB components
   */
  override def byte: Byte = {
    val r = red.toByte
    val g = green.toByte
    val b = blue.toByte
    ((r & 0xff) << 16 | (g & 0xff) << 8 | (b & 0xff)).toByte
  }
}

/**
 * A case class representing an immutable ASCII pixel.
 *
 * @param char the ASCII character of the pixel
 */
case class ImmutableAsciiPixel(char: Char) extends ImmutablePixel[Char] {

  /**
   * Gets the ASCII character of the pixel.
   *
   * @return the ASCII character of type Char
   */
  override def getPixel: Char = char

  /**
   * Gets the byte representation of the ASCII character.
   *
   * @return the byte value of the ASCII character
   */
  override def byte: Byte = char.toByte
}