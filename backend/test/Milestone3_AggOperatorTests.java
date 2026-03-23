import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellComponent;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Milestone3_AggOperatorTests {
  private CellRepository repository;
  private Cell cellA1;
  private Cell cellA2;
  private Cell cellA3;
  private Cell cellA4;
  private Cell cellA5;
  private Cell cellB1;
  private Cell cellB2;
  private Cell cellC1;
  private Cell cellC2;
  private Cell cellD1;
  private Cell cellD2;
  private Cell cellD3;
  private Cell cellE1;
  private Cell cellE2;
  private Cell cellE3;
  private Cell cellE4;

  @BeforeEach
  void setup() {
    CellRepository.resetInstance();
    repository = CellRepository.getInstance();
    cellA1 = repository.getReferenceCell(0, 0);
    cellA2 = repository.getReferenceCell(1, 0);
    cellA3 = repository.getReferenceCell(2, 0);
    cellA4 = repository.getReferenceCell(3, 0);
    cellA5 = repository.getReferenceCell(4, 0);
    cellB1 = repository.getReferenceCell(0, 1);
    cellB2 = repository.getReferenceCell(1, 1);
    cellC1 = repository.getReferenceCell(0, 2);
    cellC2 = repository.getReferenceCell(1, 2);
    cellD1 = repository.getReferenceCell(0, 3);
    cellD2 = repository.getReferenceCell(1, 3);
    cellD3 = repository.getReferenceCell(2, 3);
    cellE1 = repository.getReferenceCell(0, 4);
    cellE2 = repository.getReferenceCell(1, 4);
    cellE3 = repository.getReferenceCell(2, 4);
    cellE4 = repository.getReferenceCell(3, 4);

    cellA1.setCellValue(new CellValue(10));
    cellA2.setCellValue(new CellValue(30));
    cellB1.setCellValue(new CellValue(20));
    cellB2.setCellValue(new CellValue(40));
    cellD1.setCellValue(new CellValue(5));
    cellD2.setCellValue(new CellValue(15));
    cellE1.setCellValue(new CellValue(100));
    cellE2.setCellValue(new CellValue(150));
    cellE3.setCellValue(new CellValue(200));
    cellE4.setCellValue(new CellValue(250));

  }


  @Test
  public void operator_test1() {
    Expression expression = ExpressionParser.convertExpression("=MAX(A1:D2)");
    CellValue value = expression.evaluate();
    assertEquals(40.0, value.asDouble());  // C1 and C2 are empty

    expression = ExpressionParser.convertExpression("=MAX(A1:D2, E1, E2, 50)");
    value = expression.evaluate();
    assertEquals(150.0, value.asDouble()); // C1, C2, E2 are empty

  }

  @Test
  public void operator_test2() {
    Expression expression = ExpressionParser.convertExpression("=MIN(A1:D2)");
    CellValue value = expression.evaluate();
    assertEquals(5.0, value.asDouble());  // C1 and C2 are empty

    expression = ExpressionParser.convertExpression("=MIN(A1:D2, E1, E2, 4)");
    value = expression.evaluate();
    assertEquals(4.0, value.asDouble()); // C1, C2, E2 are empty

  }

  @Test
  public void operator_test3() {
    Expression expression = ExpressionParser.convertExpression("=MEDIAN(A1:D2)");
    CellValue value = expression.evaluate();
    assertEquals(17.5, value.asDouble());  // C1 and C2 are empty

    expression = ExpressionParser.convertExpression("=MEDIAN(A1:D2, E1, E2)");
    value = expression.evaluate();
    assertEquals(25.0, value.asDouble()); // C1, C2, E2 are empty

    expression = ExpressionParser.convertExpression("=MEDIAN(A1:D2, E1, E2, 50)");
    value = expression.evaluate();
    assertEquals(30.0, value.asDouble()); // C1, C2, E2 are empty

  }

  @Test
  public void operator_test4() {

    Expression expression = ExpressionParser.convertExpression("=MAX(A1:E2)");
    cellA4.setExpression(expression);
    assertEquals(150, cellA4.getCellValue().asDouble());

    expression = ExpressionParser.convertExpression("=MEDIAN(A1:B5, E2-E1, 20)");
    CellValue value = expression.evaluate();
    assertEquals(30.0, value.asDouble());

  }


  @Test
  public void operator_test5() {

    Expression expression = ExpressionParser.convertExpression("=MIN(A1:E3, E4, E5)");
    cellA4.setExpression(expression);
    assertEquals(5, cellA4.getCellValue().asDouble());

    expression = ExpressionParser.convertExpression("=MEDIAN(A1:E3)");
    cellA5.setExpression(expression);
    assertEquals(30, cellA5.getCellValue().asDouble());

    expression = ExpressionParser.convertExpression("=AVE(A3:A6)");
    CellValue value = expression.evaluate();
    assertEquals(17.5, value.asDouble());

  }
}
