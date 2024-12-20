package persistence.ascii

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import error.UnsupportedAsciiTableOpinionException

class AsciiCharTableOptionTest extends AnyFunSuite with Matchers {

  test("fromName should return DefaultLinear for 'default-linear'") {
    AsciiCharTableOption.fromName("default-linear") shouldBe AsciiCharTableOption.DefaultLinear
  }

  test("fromName should return DefaultNonLinear for 'default-nonlinear'") {
    AsciiCharTableOption.fromName("default-nonlinear") shouldBe AsciiCharTableOption.DefaultNonLinear
  }

  test("fromName should return NumberLinear for 'number-linear'") {
    AsciiCharTableOption.fromName("number-linear") shouldBe AsciiCharTableOption.NumberLinear
  }

  test("fromName should return NumberNonLinear for 'number-nonlinear'") {
    AsciiCharTableOption.fromName("number-nonlinear") shouldBe AsciiCharTableOption.NumberNonLinear
  }

  test("fromName should throw UnsupportedAsciiTableOpinionException for unsupported name") {
    an[UnsupportedAsciiTableOpinionException] should be thrownBy AsciiCharTableOption.fromName("unsupported")
  }
}