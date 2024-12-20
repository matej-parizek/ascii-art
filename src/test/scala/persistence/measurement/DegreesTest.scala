package persistence.measurement

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import error.UnsupportedDegreeException

class DegreesTest extends AnyFunSuite with Matchers {

  test("fromString should return D0 for '360'") {
    Degrees.fromString("360") shouldBe Degrees.D0
  }

  test("fromString should return D90 for '90'") {
    Degrees.fromString("90") shouldBe Degrees.D90
  }

  test("fromString should return D180 for '180'") {
    Degrees.fromString("180") shouldBe Degrees.D180
  }

  test("fromString should return D270 for '-90'") {
    Degrees.fromString("-90") shouldBe Degrees.D270
  }

  test("fromString should throw UnsupportedDegreeException for invalid value") {
    an[UnsupportedDegreeException] should be thrownBy Degrees.fromString("invalid")
  }

  test("fromString should return D90 for '+90'") {
    Degrees.fromString("+90") shouldBe Degrees.D90
  }

  test("fromString should return D0 for '-360'") {
    Degrees.fromString("-360") shouldBe Degrees.D0
  }
}