package persistence.command

/**
 * A trait representing a command type.
 */
trait CommandType

/**
 * An object representing a filter command type.
 */
case object FilterCommand extends CommandType

/**
 * An object representing an output command type.
 */
case object OutputCommand extends CommandType

/**
 * An object representing an input command type.
 */
case object InputCommand extends CommandType

/**
 * An object representing an ASCII command type.
 */
case object AsciiCommand extends CommandType

/**
 * An enumeration of commands with their corresponding command strings and types.
 *
 * @param command The command string.
 * @param commandType The type of the command.
 */
enum Command(val command: String, val commandType: CommandType) {
  case ImageRandom extends Command("--image-random", InputCommand)
  case Image extends Command("--image", InputCommand)
  case Rotate extends Command("--rotate", FilterCommand)
  case Scale extends Command("--scale", FilterCommand)
  case Invert extends Command("--invert", FilterCommand)
  case Flip extends Command("--flip", FilterCommand)
  case Brightness extends Command("--brightness", FilterCommand)
  case Aspect extends Command("--font-aspect-ratio", FilterCommand)
  case OutputFile extends Command("--output-file", OutputCommand)
  case OutputConsole extends Command("--output-console", OutputCommand)
  case Table extends Command("--table", AsciiCommand)
  case CustomTable extends Command("--custom-table", AsciiCommand)
  case Unknown extends Command("", AsciiCommand) // use only for testing
}

/**
 * Companion object for the Command enumeration.
 */
object Command {
  /**
   * Retrieves a Command instance from a command string.
   *
   * @param command The command string.
   * @return The corresponding Command instance.
   * @throws UnsupportedClassVersionError if the command string does not match any Command.
   */
  def fromCommand(command: String): Command =
    Command.values.find(_.command == command).getOrElse(throw new UnsupportedOperationException("Unsupported command: " + command))
}