package service.io

import persistence.image.Image

import java.io.{File, FileWriter, PrintWriter}

/**
 * Trait representing a generic exporter service.
 * @tparam T The type of the object to be exported.
 */
trait ExporterService[T] {
  /**
   * Saves the output to a given PrintWriter stream.
   * @param out The output object to be saved.
   * @param stream The PrintWriter stream to write the output to.
   */
  protected def save(out: T, stream: PrintWriter): Unit

  /**
   * Saves the output using a default method.
   * @param out The output object to be saved.
   */
  def save(out: T): Unit

  /**
   * Saves the output to a specified file path.
   * @param out The output object to be saved.
   * @param path The file path to save the output to.
   */
  protected def save(out: T, path: String): Unit
}

/**
 * Trait representing an exporter service specifically for Image objects.
 */
trait ImageExporterService extends ExporterService[Image] {

  /**
   * Saves the Image object to a given PrintWriter stream.
   * @param out The Image object to be saved.
   * @param stream The PrintWriter stream to write the image data to.
   */
  override protected def save(out: Image, stream: PrintWriter): Unit = {
    val pixelGrid = out.pixelGrid
    val pixels = pixelGrid.pixels
    val result = pixels
      .map { row =>
        row.map { it =>
          it.getPixel
        }.mkString
      }
      .mkString("\n")
    stream.println(result)
    stream.flush()
  }
}

/**
 * Class representing an image file exporter service.
 */
class ImageFileExporterService extends ImageExporterService {
  /**
   * Saves the Image object to a default file path.
   * @param out The Image object to be saved.
   */
  override def save(out: Image): Unit = save(out, "output/ascii_art.txt")

  /**
   * Saves the Image object to a specified file path.
   * @param out The Image object to be saved.
   * @param path The file path to save the image to.
   */
  override def save(out: Image, path: String): Unit = {
    val fileWriter = new PrintWriter(new FileWriter(new File(path)))
    super.save(out, fileWriter)
  }
}

/**
 * Class representing an image console exporter service.
 */
class ImageConsoleExporterService extends ImageExporterService {
  override def save(out: Image): Unit =
    super.save(out = out, stream = new PrintWriter(Console.out))

  /**
   * Throws a NotImplementedError as saving to a file path is not supported.
   * @param out The Image object to be saved.
   * @param path The file path to save the image to.
   */
  protected override def save(out: Image, path: String): Unit =
    NotImplementedError(
      "Its not implemented because, why would u use to print into console another String value")
}