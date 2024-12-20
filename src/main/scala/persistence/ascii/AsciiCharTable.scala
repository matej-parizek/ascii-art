package persistence.ascii

import scala.util.Random

/**
 * Trait representing an ASCII character table.
 *
 * @param chars the array of characters used in the table
 */
trait AsciiCharTable(var chars: Array[Char] = defaultArray) {
  /**
   * Gets the table mapping integer values to ASCII characters.
   *
   * @return a map where keys are integers and values are ASCII characters
   */
  def table: Map[Int, Char]
}

/**
 * Case class representing a non-linear ASCII character table.
 *
 * @param newChars the array of characters used in the table
 */
case class NonLinearAsciiTable(var newChars: Array[Char]) extends AsciiCharTable(newChars) {
  /**
   * Gets the non-linear table mapping integer values to ASCII characters.
   *
   * @return a map where keys are integers and values are ASCII characters
   */
  override def table: Map[Int, Char] = {
    if (chars.isEmpty) Map.empty
    else {
      val boundaries = (1 until chars.length).map(_ => Random.nextInt(255)).sorted
      val intervals = List(0) ++ boundaries :+ 255
      val intervalsWithChars = chars.zip(intervals.init)
      (0 to 255).map { key =>
        val charForKey = intervalsWithChars.find { case (_, upperBound) =>
          key >= upperBound && key < intervals(intervals.indexOf(upperBound) + 1)
        }.map(_._1).getOrElse(chars.last)
        key -> charForKey
      }.toMap
    }
  }
}

/**
 * Case class representing a linear ASCII character table.
 *
 * @param newChars the array of characters used in the table
 */
case class LinearAsciiTable(var newChars: Array[Char]) extends AsciiCharTable(newChars) {
  /**
   * Gets the linear table mapping integer values to ASCII characters.
   *
   * @return a map where keys are integers and values are ASCII characters
   */
  override def table: Map[Int, Char] = {
    if (chars.isEmpty) Map.empty
    else {
      val rangeSize = Math.ceil(256.0 / chars.length).toInt
      (0 to 255).map { key =>
        val charIndex = Math.min(key / rangeSize, chars.length - 1)
        key -> chars(charIndex)
      }.toMap
    }
  }
}