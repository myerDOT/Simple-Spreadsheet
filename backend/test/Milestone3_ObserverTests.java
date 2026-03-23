import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellComponent;
import spreadsheet.Model.Cell.CellGroup;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Expression.Expression;

import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Milestone3_ObserverTests {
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
    // C1 and C2 are not assigned values.
  }

  @Test
  public void observer_test1() {
    String raw = "=D1+D2";
    Expression expression = ExpressionParser.convertExpression(raw);
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(20.0, cellA4.getCellValue().asDouble());

    // update D1 and verify that A4's value is updated accordingly
    cellD1.setCellValue(new CellValue(10.0));
    assertEquals(25.0, cellA4.getCellValue().asDouble());
    // Update D3 and verify A4's value; should remain same since A4 does not depend on D3
    cellD3.setCellValue(new CellValue(20.0));
    assertEquals(25.0, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test2() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(120.0, cellA4.getCellValue().asDouble());

    // update B2 and verify that A4's value is updated accordingly
    cellB2.setCellValue(new CellValue(2.0));
    assertEquals(82.0, cellA4.getCellValue().asDouble());
    // Update D3 and verify A4's value; should remain same since A4 does not depend on B3
    cellD3.setCellValue(new CellValue(-2.0));
    assertEquals(82.0, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test3() {
    Expression expression = ExpressionParser.convertExpression("=COUNTA(A1:E3)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(9.0, cellA4.getCellValue().asDouble());

    // update C1 and verify that A4's value is updated accordingly
    cellC1.setCellValue(new CellValue(2.0));
    assertEquals(10.0, cellA4.getCellValue().asDouble());
    // Update D1 and verify A4's value; make D1 null
    cellD1.setCellValue(new CellValue(null));
    assertEquals(9.0, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test4() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2, A1*D1)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(170.0, cellA4.getCellValue().asDouble());

    // update D1 and verify that A4's value is updated accordingly
    cellD1.setCellValue(new CellValue(10.0));
    assertEquals(225.0, cellA4.getCellValue().asDouble());


    // Update A4's value to a constant, and verify that subsequent updates to D1 and B2 do not affect A4's value since A4 is no longer observing those cells
    cellA4.setCellValue(new CellValue(-2.0));
    assertEquals(-2, cellA4.getCellValue().asDouble());

    // Update D1's value and verify A4's value; should remain same since A4 does not depend on D1 anymore
    cellD1.setCellValue(new CellValue(100.0));
    assertEquals(-2, cellA4.getCellValue().asDouble());
    cellD2.setCellValue(new CellValue(1000.0));
    assertEquals(-2, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test5() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2, A1*D1)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(170.0, cellA4.getCellValue().asDouble());

    // update D1 and verify that A4's value is updated accordingly
    cellD1.setCellValue(new CellValue(10.0));
    assertEquals(225.0, cellA4.getCellValue().asDouble());


    // Update A4's expression and verify that subsequent updates to D1 does not affect A4's value since A4 is no longer observing D1
    expression = ExpressionParser.convertExpression("=SUM(E1:E5)");
    cellA4.setExpression(expression);
    assertEquals(700, cellA4.getCellValue().asDouble());

    // Update D1's value and verify A4's value; should remain same since A4 does not depend on D1 anymore
    cellD1.setCellValue(new CellValue(100.0));
    assertEquals(700, cellA4.getCellValue().asDouble());
    cellD2.setCellValue(new CellValue(1000.0));
    assertEquals(700, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test6() {
    Expression expression = ExpressionParser.convertExpression("=AVE(A1:D3)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(20.0, cellA4.getCellValue().asDouble());

    expression = ExpressionParser.convertExpression("=B1+B2-C1-D1");
    cellA5.setExpression(expression);
    // verify the cell value before the update
    assertEquals(55, cellA5.getCellValue().asDouble());

    // update B1 and verify that A4 and A5's values are updated accordingly
    cellB1.setCellValue(new CellValue(-10.0));
    assertEquals(15.0, cellA4.getCellValue().asDouble());
    assertEquals(25.0, cellA5.getCellValue().asDouble());


    expression = ExpressionParser.convertExpression("=C1+D1");
    cellA5.setExpression(expression);
    // verify the cell value before the update
    assertEquals(5, cellA5.getCellValue().asDouble());

    // update B1 and verify that A4 and A5's values are updated accordingly
    cellB1.setCellValue(new CellValue(-25.0));
    assertEquals(12.5, cellA4.getCellValue().asDouble());
    assertEquals(5.0, cellA5.getCellValue().asDouble());
  }

  @Test
  public void observer_test7() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2, A1*D1)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(170.0, cellA4.getCellValue().asDouble());

    // Assign an expression to D1
    expression = ExpressionParser.convertExpression("=E1+E2");
    cellD1.setExpression(expression);
    assertEquals(250, cellD1.getCellValue().asDouble());

    // Update E1's value and verify A4's value is updated accordingly
    cellE1.setCellValue(new CellValue(-10.0));
    assertEquals(140, cellD1.getCellValue().asDouble());
    assertEquals(1655, cellA4.getCellValue().asDouble());
  }

  @Test
  public void observer_test8() {
    Expression expression = ExpressionParser.convertExpression("=SUM(A1:D2, A1*D1)");
    cellA4.setExpression(expression);
    // verify the cell value before the update
    assertEquals(170.0, cellA4.getCellValue().asDouble());

    // Assign an expression to D1
    expression = ExpressionParser.convertExpression("=B1");
    cellD1.setExpression(expression);
    assertEquals(20, cellD1.getCellValue().asDouble());

    // Assign an expression to B1
    expression = ExpressionParser.convertExpression("=E3+E4");
    cellB1.setExpression(expression);
    assertEquals(450, cellB1.getCellValue().asDouble());

    // Assign an expression to E4
    expression = ExpressionParser.convertExpression("=A1");
    cellE4.setExpression(expression);
    assertEquals(10, cellE4.getCellValue().asDouble());

    // Update A1's value and verify A4's value is updated accordingly
    cellA1.setCellValue(new CellValue(-10.0));
    assertEquals(-10, cellE4.getCellValue().asDouble());
    assertEquals(190, cellB1.getCellValue().asDouble());
    assertEquals(190, cellD1.getCellValue().asDouble());
    assertEquals(-1445, cellA4.getCellValue().asDouble());


  }
}


