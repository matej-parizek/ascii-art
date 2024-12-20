package service.convert

import persistence.ascii.{AsciiCharTable, AsciiCharTableOption}
import persistence.image.{AsciiImage, ColorImage, GrayImage, Image}
import persistence.pixel.{ImmutableAsciiPixel, ImmutableColorPixel, ImmutableGrayPixel}
import persistence.pixel_grid.{PixelGridAscii, PixelGridColor, PixelGridGray}

import java.awt.image.BufferedImage

/**
 * A generic trait for converting objects of type I to objects of type O.
 *
 * @tparam I The input type.
 * @tparam O The output type.
 */
trait Converter[-I,+O] {
  /**
   * Converts an input object of type I to an output object of type O.
   *
   * @param in The input object.
   * @return The converted output object.
   */
  def convert(in: I): O
}

/**
 * A trait for converting objects of type I to Image objects.
 *
 * @tparam I The input type.
 */
trait ConverterImage[-I] extends Converter[I, Image]

/**
 * A class for converting BufferedImage objects to ColorImage objects.
 */
class BufferedToColorConverterImage extends ConverterImage[BufferedImage] {
  /**
   * Converts a BufferedImage to a ColorImage.
   *
   * @param in The input BufferedImage.
   * @return The converted ColorImage.
   */
  override def convert(in: BufferedImage): ColorImage = {
    val height = in.getHeight
    val width = in.getWidth

    val pixels: List[List[ImmutableColorPixel]] = (0 until height).map { y =>
      (0 until width).map { x =>
        val color = in.getRGB(x, y)
        val red = (color & 0xff0000) >> 16
        val green = (color & 0xff00) >> 8
        val blue = color & 0xff
        ImmutableColorPixel(red, green, blue)
      }.toList
    }.toList
    ColorImage(PixelGridColor(pixels))
  }
}

/**
 * A class for converting ColorImage objects to GrayImage objects.
 */
class ColorToGrayConverterImage extends ConverterImage[Image] {
  /**
   * Converts a ColorImage to a GrayImage.
   *
   * @param in The input ColorImage.
   * @return The converted GrayImage.
   */
  override def convert(in: Image): GrayImage = {
    in match
      case colorImage: ColorImage =>
        val height = colorImage.pixelGrid.height
        val width = colorImage.pixelGrid.width
        val pixels: List[List[ImmutableGrayPixel]] = (0 until height).map { y =>
          (0 until width).map { x =>
            val (red, green, blue) = colorImage.pixelGrid.pixels(y)(x).getPixel
            val pixel = ((0.299 * red) + (0.587 * green) + (0.114 * blue)).toInt
            ImmutableGrayPixel(pixel)
          }.toList
        }.toList
        GrayImage(PixelGridGray(pixels))

      case _ => throw UnsupportedOperationException("Only ColorImage can be converted to GrayImage")
  }
}

/**
 * A class for converting GrayImage objects to AsciiImage objects.
 */
class GrayToAsciiConverterImage extends ConverterImage[Image] {
  /**
   * Converts a GrayImage to an AsciiImage using the specified ASCII character table.
   *
   * @param in The input GrayImage.
   * @param asciiTable The ASCII character table to use for conversion.
   * @return The converted AsciiImage.
   */
  def convert(in: Image, asciiTable: AsciiCharTable): AsciiImage = {
    in match
      case grayImage: GrayImage => 
        val height = grayImage.pixelGrid.height
        val width = grayImage.pixelGrid.width
        val table = asciiTable.table
        val pixels: List[List[ImmutableAsciiPixel]] = (0 until height).map { y =>
          (0 until width).map { x =>
            val value = grayImage.pixelGrid.pixels(y)(x).getPixel.toInt
            val charForPixel = table.getOrElse(value, throw new RuntimeException())
            ImmutableAsciiPixel(charForPixel)
          }.toList
        }.toList
        AsciiImage(PixelGridAscii(pixels))
      case _ => throw new RuntimeException()
  }

  /**
   * Converts a GrayImage to an AsciiImage using a default linear ASCII character table.
   *
   * @param in The input GrayImage.
   * @return The converted AsciiImage.
   */
  override def convert(in: Image): AsciiImage = convert(in, AsciiCharTableOption.DefaultLinear.table)
}