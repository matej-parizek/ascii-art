package persistence.measurement

import error.UnsupportedDegreeException

/**
 * An enumeration representing different degrees of rotation.
 *
 * @param deg The string value representing the degree.
 */
enum Degrees(val deg: String) extends Measurement {
  /**
   * Represents a rotation of -360 degrees.
   */
  case D0 extends Degrees("-360")

  /**
   * Represents a rotation of -270 degrees.
   */
  case D90 extends Degrees("-270")

  /**
   * Represents a rotation of -180 degrees.
   */
  case D180 extends Degrees("-180")

  /**
   * Represents a rotation of -90 degrees.
   */
  case D270 extends Degrees("-90")

  /**
   * Represents a non-implemented degree.
   */
}

/**
 * Companion object for the Degrees enumeration.
 */
object Degrees {
  /**
   * A map of string aliases to their corresponding Degrees instances.
   */
  private val aliases = Map(
    "90" -> D90,
    "+90" -> D90,
    "-90" -> D270,
    "180" -> D180,
    "+180" -> D180,
    "-180" -> D180,
    "270" -> D270,
    "+270" -> D270,
    "-270" -> D90,
    "360" -> D0,
    "+360" -> D0,
    "-360" -> D0,
  )

  /**
   * Retrieves a Degrees instance from a string value.
   *
   * @param deg The string value representing the degree.
   * @return The corresponding Degrees instance.
   * @throws UnsupportedDegreeException if the value does not match any Degrees.
   */
  def fromString(deg: String): Degrees = {
    aliases.getOrElse(deg, throw UnsupportedDegreeException(deg))
  }
}