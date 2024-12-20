package service.command

import persistence.command.Command.{ImageRandom, Invert, OutputConsole}
import persistence.command.{AsciiCommand, Command, FilterCommand, InputCommand, OutputCommand}

/**
 * A generic trait for parsing commands.
 *
 * @tparam T The input type.
 * @tparam E The output type.
 */
trait CommandParser[T, E] {
  /**
   * Parses the input and returns the output.
   *
   * @param input The input to parse.
   * @return The parsed output.
   */
  def parse(input: T): E
}

/**
 * A trait for parsing ASCII commands.
 */
trait AsciiCommandParser extends CommandParser[Array[String], Unit] {
  /**
   * Returns a list of input commands.
   *
   * @return A list of input commands.
   */
  def inputCommands(): List[(Command, String)]

  /**
   * Returns a list of ASCII commands.
   *
   * @return A list of ASCII commands.
   */
  def asciiCommands(): List[(Command, String)]

  /**
   * Returns a list of filter commands.
   *
   * @return A list of filter commands.
   */
  def filtersCommands(): List[(Command, String)]

/**
   * Returns the list of output commands.
   *
   * @return The list of output commands.
   */
  def outputCommands(): List[(Command, String)]
}

/**
 * An implementation of the AsciiCommandParser trait.
 */
class AsciiCommandParserImp extends AsciiCommandParser {
  private var filterCom: List[(Command, String)] = List.empty
  private var asciiCom: List[(Command, String)] = List.empty
  private var inputCom: List[(Command, String)] = List.empty
  private var outputCom: List[(Command, String)] = List.empty

  def parse(input: Array[String]): Unit = {
    val (_, updatedFilterCom, updatedOutputCom, updatedAsciiCom, updatedInputComm) = input.foldLeft(
      (
        List.empty[Command],
        List.empty[(Command, String)], // filter
        List.empty[(Command, String)], // output
        List.empty[(Command, String)], // ascii
        List.empty[(Command, String)] // input
      )
    ) {
      case (
        (commands, filterCommands, outputCommands, asciiCommands, inputCommands),
        elem
        ) =>
        if (elem.startsWith("--"))
          val bufferCommand = Command.fromCommand(elem)
          bufferCommand match {
            case Invert => (commands :+ bufferCommand, filterCommands :+ (Invert -> "true"), outputCommands, asciiCommands, inputCommands)
            case OutputConsole => (commands :+ bufferCommand, filterCommands ,outputCommands :+ (OutputConsole -> "true"), asciiCommands, inputCommands )
            case ImageRandom => (commands :+ bufferCommand, filterCommands,outputCommands, asciiCommands, inputCommands:+ (ImageRandom -> "true"))
            case _ => (commands :+ bufferCommand, filterCommands, outputCommands,asciiCommands, inputCommands)
          }
        else {
          val lastCommand = commands.last
          lastCommand.commandType match {
            case AsciiCommand =>
              (commands, filterCommands, outputCommands, asciiCommands :+ (lastCommand -> elem), inputCommands)
            case InputCommand =>
              (commands, filterCommands, outputCommands, asciiCommands, inputCommands :+ (lastCommand -> elem))
            case FilterCommand =>
              (commands, filterCommands :+ (lastCommand -> elem), outputCommands, asciiCommands, inputCommands)
            case OutputCommand =>
              (commands, filterCommands, outputCommands :+ (lastCommand -> elem), asciiCommands, inputCommands)  
          }
        }
    }
    filterCom = updatedFilterCom
    asciiCom = updatedAsciiCom
    inputCom = updatedInputComm
    outputCom = updatedOutputCom
  }

    /**
   * Returns the list of input commands.
   *
   * @return The list of input commands.
   */
  override def inputCommands(): List[(Command, String)] = inputCom

  /**
   * Returns the list of ASCII commands.
   *
   * @return The list of ASCII commands.
   */
  override def asciiCommands(): List[(Command, String)] = asciiCom

  /**
   * Returns the list of filter commands.
   *
   * @return The list of filter commands.
   */
  override def filtersCommands(): List[(Command, String)] = filterCom
  
  /**
   * Returns the list of output commands.
   *
   * @return The list of output commands.
   */
  override def outputCommands(): List[(Command, String)] = outputCom
}