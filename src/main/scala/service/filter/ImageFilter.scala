package service.filter

import persistence.image.{GrayImage, Image}

/**
 * A generic trait for filtering elements of type I to elements of type O.
 *
 * @tparam I The input type.
 * @tparam O The output type.
 */
trait Filter[I, +O] {
  /**
   * Filters the given element.
   *
   * @param elem The element to filter.
   * @return The filtered element.
   */
  def filter(elem: I): O


  /**
   * Adds a filter operation.
   *
   * @param fun The filter operation to add.
   */
  def addOperation(fun: I => I): Unit

  /**
   * Adds multiple filter operations.
   *
   * @param fun The array of filter operations to add.
   */
  def addOperation(fun: Array[I => I]): Unit
}

/**
 * A trait for filtering Image objects.
 */
trait ImageFilter extends Filter[Image, Image] {
  /**
   * Filters the given image using the added filter operations.
   *
   * @param elem The image to filter.
   * @return The filtered image.
   */
  def filter(elem: Image): Image
}
/**
 * An implementation of the ImageFilter trait.
 */
class ImageFilterImp extends ImageFilter {
  private var filterOperation: Array[Image => Image] = Array.empty

  /**
   * Filters the given image using the added filter operations.
   *
   * @param elem The image to filter.
   * @return The filtered image.
   */
  override def filter(elem: Image): Image =
    filterOperation.foldLeft(elem) { (acc, fun) =>
      fun(acc)
    }

  /**
   * Adds a filter operation.
   *
   * @param fun The filter operation to add.
   */
  override def addOperation(fun: Image => Image): Unit = filterOperation = filterOperation :+ fun

  /**
   * Adds multiple filter operations.
   *
   * @param fun The array of filter operations to add.
   */
  override def addOperation(fun: Array[Image => Image]): Unit = filterOperation = filterOperation ++ fun

}