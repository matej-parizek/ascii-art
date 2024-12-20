package service.io

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import org.mockito.Mockito.*

import java.io.{File, FileWriter, PrintWriter, StringWriter}
import persistence.image.{AsciiImage, Image}
import persistence.pixel.ImmutableAsciiPixel
import persistence.pixel_grid.PixelGridAscii

class ExporterServiceTest extends AnyFlatSpec with Matchers {

  "ImageFileExporterService" should "save the image to the default file path" in {
    val image = AsciiImage(PixelGridAscii( List(List(new ImmutableAsciiPixel('A')))))

    val service = new ImageFileExporterService
    service.save(image)

    val file = new File("output/ascii_art.txt")
    file.exists() shouldBe true
    file.delete()
  }

  it should "save the image to a specified file path" in {
    val image = AsciiImage(PixelGridAscii( List(List(new ImmutableAsciiPixel('A')))))    
    val service = new ImageFileExporterService
    val path = "output/test_ascii_art.txt"
    service.save(image, path)

    val file = new File(path)
    file.exists() shouldBe true
    file.delete()
  }
  
}