package persistence.ascii

import error.UnsupportedAsciiTableOpinionException

/**
 * Default array of ASCII characters used for default tables.
 */
private val defaultArray: Array[Char] = Array('@', '#', '%', '&', '$', '*', '+', '=', '<', '~', '-', '!', ';', ':', ',', '_', '.', ' ')

/**
 * Array of ASCII characters used for number tables.
 */
private val numberArray: Array[Char] = Array('0', '9', '8', '7', '6', '5', '4', '3', '2', '1',' ')

/**
 * Enumeration representing different ASCII character table options.
 *
 * @param name the name of the ASCII character table option
 * @param table the ASCII character table associated with the option
 */
enum AsciiCharTableOption(val name: String, val table: AsciiCharTable) {
  case DefaultLinear extends AsciiCharTableOption("default-linear", LinearAsciiTable(defaultArray))
  case DefaultNonLinear extends AsciiCharTableOption("default-nonlinear", NonLinearAsciiTable(defaultArray))
  case NumberLinear extends AsciiCharTableOption("number-linear", LinearAsciiTable(numberArray))
  case NumberNonLinear extends AsciiCharTableOption("number-nonlinear", NonLinearAsciiTable(numberArray))
}

object AsciiCharTableOption {

  /**
   * Retrieves the `AsciiCharTableOption` corresponding to the given name.
   *
   * @param name the name of the ASCII character table option
   * @return the `AsciiCharTableOption` corresponding to the given name
   * @throws UnsupportedAsciiTableOpinionException if the name does not match any option
   */
  def fromName(name: String): AsciiCharTableOption = {
    AsciiCharTableOption.values.find(_.name == name) match {
      case Some(value) => value
      case None => throw UnsupportedAsciiTableOpinionException(name)
    }
  }
}