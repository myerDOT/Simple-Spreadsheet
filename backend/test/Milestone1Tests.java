import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.Expression.*;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class Milestone1Tests {
  private static Terminal t(double value) {
    return new Terminal(new CellValue(value));
  }

  @Test
  public void testTerminalEvalute() {
    Expression e = t(10);
    assertEquals(10, e.evaluate().asDouble());
  }

  @Test
  public void testTerminalAddOperands() {
    Expression e = t(10);
    assertThrows(ExpressionException.class, () -> e.addOperand(t(20)));
  }

  @Test
  public void testTerminalGetOperands() {
    Expression e = t(10);
    assertEquals(1, e.getOperands().size());
    assertEquals(10, e.getOperands().get(0).evaluate().asDouble());
  }

  @Test
  public void testBasicAddition() {
    Expression e = new Addition(t(10), t(20));
    assertEquals(30, e.evaluate().asDouble());
  }

  @Test
  public void testBasicSubtraction() {
    Expression e = new Subtraction(t(30), t(10));
    assertEquals(20, e.evaluate().asDouble());
  }

  @Test
  public void testBasicMultiplication() {
    Expression e = new Multiplication(t(10), t(20));
    assertEquals(200, e.evaluate().asDouble());
  }

  @Test
  public void testBasicDivision() {
    Expression e = new Division(t(20), t(10));
    assertEquals(2, e.evaluate().asDouble());
  }

  // ---------------------- ADDITION (5) ----------------------

  @Test
  public void testComplexAddition1() {
    // testing (10 + 20) + (30 + (40 + 50)) = 150
    Expression e =
        new Addition(
            new Addition(t(10), t(20)),
            new Addition(t(30), new Addition(t(40), t(50))));
    assertEquals(150, e.evaluate().asDouble());
  }

  @Test
  public void testComplexAddition2() {
    // testing (100 - (20 * 3)) + ((48 / 6) + (7 - 2)) = 53
    Expression e =
        new Addition(
            new Subtraction(t(100), new Multiplication(t(20), t(3))),
            new Addition(new Division(t(48), t(6)), new Subtraction(t(7), t(2))));
    assertEquals(53, e.evaluate().asDouble());
  }

  @Test
  public void testComplexAddition3() {
    // testing (5 + (6 * 7)) + ((80 / 8 + 9) + 10) = 76
    Expression e =
        new Addition(
            new Addition(t(5), new Multiplication(t(6), t(7))),
            new Addition(new Addition(new Division(t(80), t(8)), t(9)), t(10)));
    assertEquals(76, e.evaluate().asDouble());
  }

  @Test
  public void testComplexAddition4() {
    // testing ((1 + 2) + (3 + 4)) + ((5 + 6) + (7 + 8)) = 36
    Expression e =
        new Addition(
            new Addition(new Addition(t(1), t(2)), new Addition(t(3), t(4))),
            new Addition(new Addition(t(5), t(6)), new Addition(t(7), t(8))));
    assertEquals(36, e.evaluate().asDouble());
  }

  @Test
  public void testComplexAddition5() {
    // testing ((200 / 5) + ((18 - 3) * (2 + 1))) + 4 = 89
    Expression e =
        new Addition(
            new Addition(
                new Division(t(200), t(5)),
                new Multiplication(new Subtraction(t(18), t(3)), new Addition(t(2), t(1)))),
            t(4));
    assertEquals(89, e.evaluate().asDouble());
  }

// ---------------------- SUBTRACTION (5) ----------------------

  @Test
  public void testComplexSubtraction1() {
    // testing 100 - (20 + (30 - (40 / 2))) = 70
    Expression e =
        new Subtraction(
            t(100),
            new Addition(t(20), new Subtraction(t(30), new Division(t(40), t(2)))));
    assertEquals(70, e.evaluate().asDouble());
  }

  @Test
  public void testComplexSubtraction2() {
    // testing ((50 * 2) - (60 / 3)) - (10 + 5) = 65
    Expression e =
        new Subtraction(
            new Subtraction(new Multiplication(t(50), t(2)), new Division(t(60), t(3))),
            new Addition(t(10), t(5)));
    assertEquals(65, e.evaluate().asDouble());
  }

  @Test
  public void testComplexSubtraction3() {
    // testing (200 + 30) - ((12 * 5) + (18 / 3)) = 164
    Expression e =
        new Subtraction(
            new Addition(t(200), t(30)),
            new Addition(new Multiplication(t(12), t(5)), new Division(t(18), t(3))));
    assertEquals(164, e.evaluate().asDouble());
  }

  @Test
  public void testComplexSubtraction4() {
    // testing ((9 + 1) * (8 - 3)) - ((100 / 4) + (6 * 2)) = 13
    Expression e =
        new Subtraction(
            new Multiplication(new Addition(t(9), t(1)), new Subtraction(t(8), t(3))),
            new Addition(new Division(t(100), t(4)), new Multiplication(t(6), t(2))));
    assertEquals(13, e.evaluate().asDouble());
  }

  @Test
  public void testComplexSubtraction5() {
    // testing (500 / 5) - ((30 - 10) * (4 + 1)) = 0
    Expression e =
        new Subtraction(
            new Division(t(500), t(5)),
            new Multiplication(new Subtraction(t(30), t(10)), new Addition(t(4), t(1))));
    assertEquals(0, e.evaluate().asDouble());
  }

// ---------------------- MULTIPLICATION (5) ----------------------

  @Test
  public void testComplexMultiplication1() {
    // testing (2 + 3) * ((10 - 4) * (8 / 2)) = 120
    Expression e =
        new Multiplication(
            new Addition(t(2), t(3)),
            new Multiplication(new Subtraction(t(10), t(4)), new Division(t(8), t(2))));
    assertEquals(120, e.evaluate().asDouble());
  }

  @Test
  public void testComplexMultiplication2() {
    // testing (100 / 5) * ((7 + 1) - (3 * 2)) = 40
    Expression e =
        new Multiplication(
            new Division(t(100), t(5)),
            new Subtraction(new Addition(t(7), t(1)), new Multiplication(t(3), t(2))));
    assertEquals(40, e.evaluate().asDouble());
  }

  @Test
  public void testComplexMultiplication3() {
    // testing ((6 - 2) * (5 + 1)) * ((18 / 3) - 1) = 120
    Expression e =
        new Multiplication(
            new Multiplication(new Subtraction(t(6), t(2)), new Addition(t(5), t(1))),
            new Subtraction(new Division(t(18), t(3)), t(1)));
    assertEquals(120, e.evaluate().asDouble());
  }

  @Test
  public void testComplexMultiplication4() {
    // testing ((2 * 3) * (4 * 5)) * ((6 / 2) + 1) = 480
    Expression e =
        new Multiplication(
            new Multiplication(
                new Multiplication(t(2), t(3)),
                new Multiplication(t(4), t(5))),
            new Addition(new Division(t(6), t(2)), t(1)));
    assertEquals(480, e.evaluate().asDouble());
  }

  @Test
  public void testComplexMultiplication5() {
    // testing (9 - 4) * ((50 / 5) + (2 * 3)) = 80
    Expression e =
        new Multiplication(
            new Subtraction(t(9), t(4)),
            new Addition(new Division(t(50), t(5)), new Multiplication(t(2), t(3))));
    assertEquals(80, e.evaluate().asDouble());
  }

// ---------------------- DIVISION (5) ----------------------

  @Test
  public void testComplexDivision1() {
    // testing ((60 + 40) - 20) / ((8 + 2) * 2) = 4
    Expression e =
        new Division(
            new Subtraction(new Addition(t(60), t(40)), t(20)),
            new Multiplication(new Addition(t(8), t(2)), t(2)));
    assertEquals(4, e.evaluate().asDouble());
  }

  @Test
  public void testComplexDivision2() {
    // testing (72 / 3) / ((9 - 1) / 2) = 6
    Expression e =
        new Division(
            new Division(t(72), t(3)),
            new Division(new Subtraction(t(9), t(1)), t(2)));
    assertEquals(6, e.evaluate().asDouble());
  }

  @Test
  public void testComplexDivision3() {
    // testing ((5 + 3) * (12 - 2)) / ((40 / 5) + (6 + 2)) = 5
    Expression e =
        new Division(
            new Multiplication(new Addition(t(5), t(3)), new Subtraction(t(12), t(2))),
            new Addition(new Division(t(40), t(5)), new Addition(t(6), t(2))));
    assertEquals(5, e.evaluate().asDouble());
  }

  @Test
  public void testComplexDivision4() {
    // testing (200 / 2) / ((10 * 5) - (10 + 20)) = 5
    Expression e =
        new Division(
            new Division(t(200), t(2)),
            new Subtraction(new Multiplication(t(10), t(5)), new Addition(t(10), t(20))));
    assertEquals(5, e.evaluate().asDouble());
  }

  @Test
  public void testComplexDivision5() {
    // testing ((9 + 3) / (6 - 2)) / ((8 / 2) / (3 - 1)) = 1.5
    Expression e =
        new Division(
            new Division(new Addition(t(9), t(3)), new Subtraction(t(6), t(2))),
            new Division(new Division(t(8), t(2)), new Subtraction(t(3), t(1))));
    assertEquals(1.5, e.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_constant(){
    String raw = "11.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }
  @Test
  public void testEvaluate_constantAsExpr(){
    String raw = "=11.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }
  @Test
  public void testEvaluate_SimpleArithmetic1(){
    String raw = "=5+3*2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }
  @Test
  public void testEvaluate_SimpleArithmetic2(){
    String raw = "=(1+9)+4*2";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(18.0, value.asDouble());
  }
  @Test
  public void testEvaluate_SimpleArithmetic3(){
    String raw = "=(1+2+3+4+5)*2-30/2.5*5";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(-30.0, value.asDouble());
  }
  @Test
  public void testEvaluate_SimpleArithmetic4(){
    String raw = "=2+10*3+10/4.0";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(34.5, value.asDouble());
  }
  @Test
  public void testEvaluate_SimpleArithmetic5(){
    String raw = "=5+4*(2+100/(10.5-2.5))";
    Expression expression = ExpressionParser.convertExpression(raw);
    CellValue value = expression.evaluate();
    assertEquals(63.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic1() {
    // ((8+2)*(3+(4*5)))/2 = 115
    String raw = "=((8+2)*(3+(4*5)))/2";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Division(
            new Multiplication(
                new Addition(t(8), t(2)),
                new Addition(
                    t(3),
                    new Multiplication(t(4), t(5))
                )
            ),
            t(2)
        );
    assertEquals(expected, expression);

    CellValue value = expression.evaluate();
    assertEquals(115.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic2() {
    // ((10-(2+3))*((6/2)+(7-4))) = 30
    String raw = "=((10-(2+3))*((6/2)+(7-4)))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Multiplication(
            new Subtraction(
                t(10),
                new Addition(t(2), t(3))
            ),
            new Addition(
                new Division(t(6), t(2)),
                new Subtraction(t(7), t(4))
            )
        );

    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(30.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic3() {
    // ((2.5*(8-(3+1)))+(12/(3*(2+2)))) = 11
    String raw = "=((2.5*(8-(3+1)))+(12/(3*(2+2))))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Addition(
            new Multiplication(
                t(2.5),
                new Subtraction(
                    t(8),
                    new Addition(t(3), t(1))
                )
            ),
            new Division(
                t(12),
                new Multiplication(
                    t(3),
                    new Addition(t(2), t(2))
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic4() {
    // ((100/((5+5)*(2+3)))+(7*(9-(4+2)))) = 23
    String raw = "=((100/((5+5)*(2+3)))+(7*(9-(4+2))))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Addition(
            new Division(
                t(100),
                new Multiplication(
                    new Addition(t(5), t(5)),
                    new Addition(t(2), t(3))
                )
            ),
            new Multiplication(
                t(7),
                new Subtraction(
                    t(9),
                    new Addition(t(4), t(2))
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(23.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic5() {
    // ((((3+7)*2)-(5*(6-4)))+((9+1)/5)) = 12
    String raw = "=((((3+7)*2)-(5*(6-4)))+((9+1)/5))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Addition(
            new Subtraction(
                new Multiplication(
                    new Addition(t(3), t(7)),
                    t(2)
                ),
                new Multiplication(
                    t(5),
                    new Subtraction(t(6), t(4))
                )
            ),
            new Division(
                new Addition(t(9), t(1)),
                t(5)
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(12.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic6() {
    // (((1+2)*(3+4)*(5-2))/((6-3)+((8/2)-1))) = 10.5
    String raw = "=(((1+2)*(3+4)*(5-2))/((6-3)+((8/2)-1)))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Division(
            new Multiplication(
                new Multiplication(
                    new Addition(t(1), t(2)),
                    new Addition(t(3), t(4))
                ),
                new Subtraction(t(5), t(2))
            ),
            new Addition(
                new Subtraction(t(6), t(3)),
                new Subtraction(
                    new Division(t(8), t(2)),
                    t(1)
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(10.5, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic7() {
    // ((50/(2*(3+2)))+((4+6)*(7-(1+1)))) = 55
    String raw = "=((50/(2*(3+2)))+((4+6)*(7-(1+1))))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Addition(
            new Division(
                t(50),
                new Multiplication(
                    t(2),
                    new Addition(t(3), t(2))
                )
            ),
            new Multiplication(
                new Addition(t(4), t(6)),
                new Subtraction(
                    t(7),
                    new Addition(t(1), t(1))
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(55.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic8() {
    // ((((2+3)+4)*(10/(5-3)))-(6*(8/(4-2)))) = 21
    String raw = "=((((2+3)+4)*(10/(5-3)))-(6*(8/(4-2))))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Subtraction(
            new Multiplication(
                new Addition(
                    new Addition(t(2), t(3)),
                    t(4)
                ),
                new Division(
                    t(10),
                    new Subtraction(t(5), t(3))
                )
            ),
            new Multiplication(
                t(6),
                new Division(
                    t(8),
                    new Subtraction(t(4), t(2))
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(21.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic9() {
    // ((4*(6-(2+1)))+((9-3)*(8/(2+2)))) = 24
    String raw = "=((4*(6-(2+1)))+((9-3)*(8/(2+2))))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Addition(
            new Multiplication(
                t(4),
                new Subtraction(
                    t(6),
                    new Addition(t(2), t(1))
                )
            ),
            new Multiplication(
                new Subtraction(t(9), t(3)),
                new Division(
                    t(8),
                    new Addition(t(2), t(2))
                )
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(24.0, value.asDouble());
  }

  @Test
  public void testEvaluate_ComplexArithmetic10() {
    // ((3+(4*(5-(6/2))))*((8-3)/(2+3))) = 11
    String raw = "=((3+(4*(5-(6/2))))*((8-3)/(2+3)))";
    Expression expression = ExpressionParser.convertExpression(raw);
    Expression expected =
        new Multiplication(
            new Addition(
                t(3),
                new Multiplication(
                    t(4),
                    new Subtraction(
                        t(5),
                        new Division(t(6), t(2))
                    )
                )
            ),
            new Division(
                new Subtraction(t(8), t(3)),
                new Addition(t(2), t(3))
            )
        );
    assertEquals(expected, expression);
    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }
}