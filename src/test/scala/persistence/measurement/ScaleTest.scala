package persistence.measurement

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import error.UnsupportedScaleException

class ScaleTest extends AnyFunSuite with Matchers {

  test("fromString should return S025 for '0.25'") {
    Scale.fromString("0.25") shouldBe Scale.S025
  }

  test("fromString should return S100 for '1'") {
    Scale.fromString("1") shouldBe Scale.S100
  }

  test("fromString should return S400 for '4'") {
    Scale.fromString("4") shouldBe Scale.S400
  }

  test("fromString should throw UnsupportedScaleException for invalid value") {
    an[UnsupportedScaleException] should be thrownBy Scale.fromString("invalid")
  }

  test("fromString should throw UnsupportedScaleException for empty string") {
    an[UnsupportedScaleException] should be thrownBy Scale.fromString("")
  }
}