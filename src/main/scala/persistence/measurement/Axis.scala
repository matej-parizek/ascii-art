package persistence.measurement

/**
 * An enumeration representing different axes of measurement.
 *
 * @param axis The character representing the axis.
 */
enum Axis(val axis: Char) extends Measurement {
  /**
   * The X axis.
   */
  case X extends Axis('x')
  
  /**
   * The Y axis.
   */
  case Y extends Axis('y')
  
  /**
   * The diagonal axis.
   */
  case Diagonal extends Axis('d')
}

/**
 * Companion object for the Axis enumeration.
 */
object Axis:
  /**
   * Retrieves an Axis instance from a character value.
   *
   * @param value The character value representing the axis.
   * @return The corresponding Axis instance.
   * @throws IllegalArgumentException if the value does not match any Axis.
   */
  def fromValue(value: Char): Axis =
    Axis.values.find(_.axis == value).getOrElse(throw new IllegalArgumentException(s"Invalid value: $value"))