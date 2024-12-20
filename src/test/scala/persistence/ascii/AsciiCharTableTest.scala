package persistence.ascii

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class AsciiCharTableTest extends AnyFunSuite with Matchers {

  test("LinearAsciiTable should map integer values to ASCII characters linearly") {
    val table = LinearAsciiTable(Array('A', 'B', 'C')).table
    table(0) shouldBe 'A'
    table(86) shouldBe 'B'
    table(172) shouldBe 'C'
    table(255) shouldBe 'C'
  }

  test("NonLinearAsciiTable should map integer values to ASCII characters non-linearly") {
    val table = NonLinearAsciiTable(Array('A', 'B', 'C')).table
    table.values.toSet should contain allOf ('A', 'B', 'C')
  }

  test("LinearAsciiTable should handle empty character array") {
    val table = LinearAsciiTable(Array()).table
    table shouldBe empty
  }

  test("NonLinearAsciiTable should handle empty character array") {
    val table = NonLinearAsciiTable(Array()).table
    table shouldBe empty
  }

  test("LinearAsciiTable should handle single character array") {
    val table = LinearAsciiTable(Array('A')).table
    table.values.toSet shouldBe Set('A')
  }

  test("NonLinearAsciiTable should handle single character array") {
    val table = NonLinearAsciiTable(Array('A')).table
    table.values.toSet shouldBe Set('A')
  }
}