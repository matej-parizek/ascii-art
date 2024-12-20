package persistence.measurement

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class AxisTest extends AnyFunSuite with Matchers {

  test("fromValue should return X for 'x'") {
    Axis.fromValue('x') shouldBe Axis.X
  }

  test("fromValue should return Y for 'y'") {
    Axis.fromValue('y') shouldBe Axis.Y
  }

  test("fromValue should return Diagonal for 'd'") {
    Axis.fromValue('d') shouldBe Axis.Diagonal
  }

  test("fromValue should throw IllegalArgumentException for invalid value") {
    an[IllegalArgumentException] should be thrownBy Axis.fromValue('z')
  }
}