package persistence.measurement

import error.UnsupportedScaleException

/**
 * An enumeration representing different scales of measurement.
 *
 * @param scale The string value representing the scale.
 */
enum Scale(val scale: String) extends Measurement {
  /**
   * Represents a scale of 0.25.
   */
  case S025 extends Scale("0.25")

  /**
   * Represents a scale of 1.
   */
  case S100 extends Scale("1")

  /**
   * Represents a scale of 4.
   */
  case S400 extends Scale("4")
}

/**
 * Companion object for the Scale enumeration.
 */
object Scale {
  /**
   * A map of string aliases to their corresponding Scale instances.
   */
  private val aliases = Map(
    "0.25" -> Scale.S025,
    "1" -> Scale.S100,
    "4" -> Scale.S400
  )

  /**
   * Retrieves a Scale instance from a string value.
   *
   * @param value The string value representing the scale.
   * @return The corresponding Scale instance.
   * @throws UnsupportedScaleException if the value does not match any Scale.
   */
  def fromString(value: String): Scale = 
    aliases.getOrElse(value, throw UnsupportedScaleException(value))
}