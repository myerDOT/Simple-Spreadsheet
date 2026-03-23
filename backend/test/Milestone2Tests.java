import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Milestone2Tests {

  private CellRepository repository;

  // A1..F4 (0-indexed rows/cols in repository.getReferenceCell)
  private Cell cellA1, cellB1, cellC1, cellD1, cellE1, cellF1;
  private Cell cellA2, cellB2, cellC2, cellD2, cellE2, cellF2;
  private Cell cellA3, cellB3, cellC3, cellD3, cellE3, cellF3;
  private Cell cellA4, cellB4, cellC4, cellD4, cellE4, cellF4;

  @BeforeEach
  void setup() {
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();

    // Row 1
    cellA1 = repository.getReferenceCell(0, 0);
    cellB1 = repository.getReferenceCell(0, 1);
    cellC1 = repository.getReferenceCell(0, 2);
    cellD1 = repository.getReferenceCell(0, 3);
    cellE1 = repository.getReferenceCell(0, 4);
    cellF1 = repository.getReferenceCell(0, 5);

    // Row 2
    cellA2 = repository.getReferenceCell(1, 0);
    cellB2 = repository.getReferenceCell(1, 1);
    cellC2 = repository.getReferenceCell(1, 2);
    cellD2 = repository.getReferenceCell(1, 3);
    cellE2 = repository.getReferenceCell(1, 4);
    cellF2 = repository.getReferenceCell(1, 5);

    // Row 3
    cellA3 = repository.getReferenceCell(2, 0);
    cellB3 = repository.getReferenceCell(2, 1);
    cellC3 = repository.getReferenceCell(2, 2);
    cellD3 = repository.getReferenceCell(2, 3);
    cellE3 = repository.getReferenceCell(2, 4);
    cellF3 = repository.getReferenceCell(2, 5);

    // Row 4
    cellA4 = repository.getReferenceCell(3, 0);
    cellB4 = repository.getReferenceCell(3, 1);
    cellC4 = repository.getReferenceCell(3, 2);
    cellD4 = repository.getReferenceCell(3, 3);
    cellE4 = repository.getReferenceCell(3, 4);
    cellF4 = repository.getReferenceCell(3, 5);

    // Assign values (leave some blanks unassigned: C1, C2, B3, E3, A4, D4, F4, etc.)
    cellA1.setCellValue(new CellValue(10));
    cellB1.setCellValue(new CellValue(20));
    cellD1.setCellValue(new CellValue(5));
    cellE1.setCellValue(new CellValue(-2));
    cellF1.setCellValue(new CellValue(0.5));

    cellA2.setCellValue(new CellValue(30));
    cellB2.setCellValue(new CellValue(40));
    cellD2.setCellValue(new CellValue(15));
    cellE2.setCellValue(new CellValue(3.5));
    cellF2.setCellValue(new CellValue(-10));

    cellA3.setCellValue(new CellValue(7));
    cellC3.setCellValue(new CellValue(8));
    cellD3.setCellValue(new CellValue(-4));
    cellF3.setCellValue(new CellValue(12));

    cellB4.setCellValue(new CellValue(2));
    cellC4.setCellValue(new CellValue(-6));
    cellE4.setCellValue(new CellValue(9));

    cellC1.setCellValue(new CellValue("hello"));   // string, non-numeric
    cellB3.setCellValue(new CellValue("foo"));     // string, non-numeric
    cellE3.setCellValue(new CellValue("42"));      // string (looks numeric, but still a string)

    cellA4.setExpression(ExpressionParser.convertExpression("=2+4"));
    cellD4.setExpression(ExpressionParser.convertExpression("=1+3"));
  }

  // ---------------------------------------------------------------------------
  // 15 more ARITHMETIC tests (cell references + pemdas)
  // ---------------------------------------------------------------------------

  @Test
  public void testEvaluate_Arithmetic_CellRefs1() {
    String raw = "=A1+B1+D1";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(35.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs2() {
    String raw = "=A2-B2+D2";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(5.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs3() {
    String raw = "=B2/A1";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs4() {
    String raw = "=(A1+D1)*A3";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(105.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs5() {
    String raw = "=E1*B1+F2";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(-50.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs6() {
    String raw = "=(F3-D3)*B4";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(32.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs7() {
    String raw = "=C3*C4";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(-48.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs8() {
    String raw = "=E4/B4";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.5, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs9() {
    String raw = "=(A2+B2)/A1";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(7.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs10() {
    String raw = "=(D2-D1)/B4";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(5.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs11() {
    String raw = "=((A1+B1)-(A2-B2))";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(40.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs12() {
    String raw = "=(F1*20)+(E2*10)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(45.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs13() {
    String raw = "=A3+B4+C4";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(3.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs14() {
    String raw = "=A1*(B1-E1)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(220.0, expression.evaluate().asDouble());
  }

  @Test
  public void testEvaluate_Arithmetic_CellRefs15() {
    String raw = "=(D3*D2)+(E1*F2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(-40.0, expression.evaluate().asDouble());
  }

  // ---------------------------------------------------------------------------
  // 15 AGGREGATE tests (cell groups): SUM, AVE, COUNT, COUNTA
  // ---------------------------------------------------------------------------

  // ---- SUM (4) ----
  @Test
  public void testAggregate_SUM_1() {
    String raw = "=SUM(A1:B2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(100.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_SUM_2() {
    String raw = "=SUM(D1:E2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(21.5, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_SUM_3() {
    String raw = "=SUM(C3:D3)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_SUM_4() {
    String raw = "=SUM(A1:D2)"; // includes blanks (e.g., C1, C2) depending on your model
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(120.0, expression.evaluate().asDouble());
  }

  // ---- AVE (4) ----
  @Test
  public void testAggregate_AVE_1() {
    String raw = "=AVE(A1:B2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(25.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_AVE_2() {
    String raw = "=AVE(D1:E2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(5.375, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_AVE_3() {
    String raw = "=AVE(C3:D3)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(2.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_AVE_4() {
    String raw = "=AVE(B4:C4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(-2.0, expression.evaluate().asDouble());
  }

  // ---- COUNT (4) ----
  @Test
  public void testAggregate_COUNT_1() {
    String raw = "=COUNT(A1:B2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_COUNT_2() {
    String raw = "=COUNT(D1:E2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_COUNT_3() {
    String raw = "=COUNT(C3:D3)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(2.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_COUNT_4() {
    String raw = "=COUNT(B4:C4)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(2.0, expression.evaluate().asDouble());
  }

  // ---- COUNTA (3) ----
  @Test
  public void testAggregate_COUNTA_1() {
    String raw = "=COUNTA(A1:B2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_COUNTA_2() {
    String raw = "=COUNTA(D1:E2)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(4.0, expression.evaluate().asDouble());
  }

  @Test
  public void testAggregate_COUNTA_3() {
    String raw = "=COUNTA(C3:D3)";
    Expression expression = ExpressionParser.convertExpression(raw);
    assertEquals(2.0, expression.evaluate().asDouble());
  }

  // ---------------------------------------------------------------------------
  // COUNT vs COUNTA differentiation tests (strings + blanks)
  // Assumption: COUNT counts numeric cells only; COUNTA counts non-blank cells.
  // ---------------------------------------------------------------------------

//  @Test
//  public void testAggregate_COUNT_vs_COUNTA_SingleRowRangeWithString() {
//    // A1=10, B1=20, C1="hello"
//    Expression count = ExpressionParser.convertExpression("=COUNT(A1:C1)");
//    Expression countA = ExpressionParser.convertExpression("=COUNTA(A1:C1)");
//    assertEquals(2.0, count.evaluate().asDouble());
//    assertEquals(3.0, countA.evaluate().asDouble());
//  }

//  @Test
//  public void testAggregate_COUNT_vs_COUNTA_BlockWithStringAndBlank() {
//    // A1=10, B1=20, C1="hello"
//    // A2=30, B2=40, C2 blank
//    Expression count = ExpressionParser.convertExpression("=COUNT(A1:C2)");
//    Expression countA = ExpressionParser.convertExpression("=COUNTA(A1:C2)");
//    assertEquals(4.0, count.evaluate().asDouble());   // numeric only
//    assertEquals(5.0, countA.evaluate().asDouble());  // counts C1 string, ignores blank C2
//  }

//  @Test
//  public void testAggregate_COUNT_vs_COUNTA_BlockWithMultipleStrings() {
//    // A3=7,  B3="foo", C3=8
//    Expression count = ExpressionParser.convertExpression("=COUNT(A3:C3)");
//    Expression countA = ExpressionParser.convertExpression("=COUNTA(A3:C3)");
//    assertEquals(2.0, count.evaluate().asDouble());
//    assertEquals(3.0, countA.evaluate().asDouble());
//  }

//  @Test
//  public void testAggregate_COUNT_vs_COUNTA_LargerBlockWithStringsAndBlanks() {
//    // A1..C3 includes:
//    // numeric: A1,B1,A2,B2,A3,C3 (6)
//    // strings: C1, B3 (2)
//    // blanks: C2 (1)
//    Expression count = ExpressionParser.convertExpression("=COUNT(A1:C3)");
//    Expression countA = ExpressionParser.convertExpression("=COUNTA(A1:C3)");
//    assertEquals(6.0, count.evaluate().asDouble());
//    assertEquals(8.0, countA.evaluate().asDouble());
//  }

//  @Test
//  public void testAggregate_COUNT_vs_COUNTA_StringThatLooksNumericStillNotCounted() {
//    // E3 is "42" (string), not a numeric CellValue
//    // E2 is 3.5 (numeric), E4 is 9 (numeric)
//    Expression count = ExpressionParser.convertExpression("=COUNT(E2:E4)");
//    Expression countA = ExpressionParser.convertExpression("=COUNTA(E2:E4)");
//    assertEquals(2.0, count.evaluate().asDouble());   // E2, E4
//    assertEquals(3.0, countA.evaluate().asDouble());  // E2, E3, E4
//  }

  // ---------------------------------------------------------------------------
  // A few aggregate sanity checks that avoid SUM/AVE over strings (to prevent
  // “what should SUM do with text?” ambiguity). These are optional but useful.
  // ---------------------------------------------------------------------------

  @Test
  public void testAggregate_SUM_NumericOnlyRangeUnaffectedByStringsElsewhere() {
    // A1=10, B1=20, A2=30, B2=40
    Expression sum = ExpressionParser.convertExpression("=SUM(A1:B2)");
    assertEquals(100.0, sum.evaluate().asDouble());
  }

  @Test
  public void testAggregate_AVE_NumericOnlyRange() {
    // (10+20+30+40)/4 = 25
    Expression ave = ExpressionParser.convertExpression("=AVE(A1:B2)");
    assertEquals(25.0, ave.evaluate().asDouble());
  }

  @Test
  public void testExpressionInCell() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A4:D4)+10");
    assertEquals(16.0, expression.evaluate().asDouble());
  }

  // Test toString

  @Test
  public void testArithmeticToString() {
    Expression expression = ExpressionParser.convertExpression("=A1+A2-2+3/4*6");
    assertEquals("A1+A2-2+3/4*6", expression.toString());
  }

  @Test
  public void testAveToString() {
    Expression expression = ExpressionParser.convertExpression("=AVE(A1:D2,A3:D4)");
    assertEquals("AVE(A1:D2,A3:D4)", expression.toString());
  }

  @Test
  public void testSumToString() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2,A3:D4)");
    assertEquals("SUM(A1:D2,A3:D4)", expression.toString());
  }

  @Test
  public void testCountToString() {
    Expression expression = ExpressionParser.convertExpression("=COUNT(A1:D2,A3:D4)");
    assertEquals("COUNT(A1:D2,A3:D4)", expression.toString());
  }

  @Test
  public void testCountAToString() {
    Expression expression = ExpressionParser.convertExpression("=COUNTA(A1:D2,A3:D4)");
    assertEquals("COUNTA(A1:D2,A3:D4)", expression.toString());
  }
}
