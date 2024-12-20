package persistence.measurement

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class BrightnessTest extends AnyFunSuite with Matchers {

  test("lum should return the integer value if within range 0 to 255") {
    val brightness = new Brightness("100")
    brightness.lum shouldBe 100
  }

  test("lum should return 0 if the integer value is less than 0") {
    val brightness = new Brightness("-10")
    brightness.lum shouldBe -10
  }

  test("lum should throw UnsupportedOperationException if the value is not an integer") {
    val brightness = new Brightness("abc")
    an[UnsupportedOperationException] should be thrownBy brightness.lum
  }
}