package service.io

import org.mockito.Mockito.{mockStatic, when}
import org.mockito.MockedStatic
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

class ImageImportServiceTest extends AnyFunSuite with Matchers {

  val imageImportService = new ImageImportService

  def createMockBufferedImage(): BufferedImage = {
    new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB)
  }

  test("load should return a BufferedImage when a valid file path is provided") {
    val filePath = "src/test/resources/test_image.png"
    val bufferedImage = createMockBufferedImage()

    val mockedStatic: MockedStatic[ImageIO] = mockStatic(classOf[ImageIO])
    mockedStatic.when(() => ImageIO.read(new File(filePath))).thenReturn(bufferedImage)

    try {
      val result = imageImportService.load(filePath)
      result shouldBe bufferedImage
    } finally {
      mockedStatic.close()
    }
  }

  test("load should throw an exception when the file does not exist") {
    val filePath = "non_existent_file.png"

    assertThrows[Exception] {
      imageImportService.load(filePath)
    }
  }
}
