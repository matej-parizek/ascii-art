package persistence.measurement

/**
 * A class representing the brightness measurement.
 *
 * @param value The string value representing the brightness.
 * @throws UnsupportedOperationException if the value cannot be converted to an integer.
 */
class Brightness(value: String) extends Measurement {
  /**
   * Calculates the luminance value.
   *
   * @return The luminance value, constrained between 0 and 255.
   * @throws UnsupportedOperationException if the value cannot be converted to an integer.
   */
  def lum: Int =
    value.toIntOption match {
      case Some(intValue) => intValue
      case None => throw UnsupportedOperationException("Unsupported brightness value: " + value)
    }
}