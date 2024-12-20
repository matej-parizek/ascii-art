package service.io

import error.DirectoryNotFoundException

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import scala.util.Random

/**
 * A generic trait for services that import data.
 *
 * @tparam T The type of the input data.
 * @tparam U The type of the output data.
 */
trait ImporterService[-T, +U] {
  /**
   * Loads data from the given input.
   *
   * @param in The input data.
   * @return The loaded data.
   */
  def load(in: T): U
}

/**
 * A trait for services that import images.
 */
trait ImageImporterService extends ImporterService[String, BufferedImage]

/**
 * A service that imports images from a file path and converts them to a ColorImage.
 */
class ImageImportService
    extends ImageImporterService {
  /**
   * Loads an image from the given file path and converts it to a ColorImage.
   *
   * @param in The file path of the image.
   * @return The loaded ColorImage.
   */
  override def load(in: String): BufferedImage = {
    val file = new File(in)
    ImageIO.read(file)
  }
}

/**
 * A service that imports a random image from a directory.
 */
class RandomImageImporterService
    extends ImageImporterService {
  /**
   * Loads a random image from the given directory.
   *
   * @param in The directory path containing images.
   * @return The loaded BufferedImage.
   * @throws DirectoryNotFoundException if the provided path is not a directory.
   */
  override def load(in: String): BufferedImage = {
    val file = new File(in)
    if (!file.isDirectory)
      throw DirectoryNotFoundException()
    val random = Random.nextInt(file.listFiles().length)
    val image = file.listFiles()(random)
    ImageIO.read(image)
  }
}