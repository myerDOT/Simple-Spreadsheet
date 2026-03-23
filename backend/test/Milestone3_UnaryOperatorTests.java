import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellComponent;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Milestone3_UnaryOperatorTests {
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
  public void unaryOperator_test1(){
    String raw = "=++10";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(11.0, value.asDouble());
  }
  @Test
  public void unaryOperator_test2(){
    String raw = "=++A2";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(31.0, value.asDouble());
  }
  @Test
  public void unaryOperator_test3(){
    String raw = "=SUM(++A2,++A1,++20)";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(63.0, value.asDouble());
  }
  @Test
  public void unaryOperator_test4(){
    String raw = "=++A1+ ++A2 + ++20";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(63.0, value.asDouble());
  }

  @Test
  public void unaryOperator_test5(){
    String raw = "=--A2";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(29.0, value.asDouble());
  }

  @Test
  public void unaryOperator_test6(){
    String raw = "=SUM(--A2 - --A1,--20)";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(39.0, value.asDouble());
  }
  @Test
  public void unaryOperator_test7(){
    String raw = "=NEG(A2-A1)";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(-20.0, value.asDouble());
  }
  @Test
  public void unaryOperator_test8(){
    String raw = "=ABS(A1-A2)";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(20.0, value.asDouble());
  }


  @Test
  public void unaryOperator_test9(){
    String raw = "=SUM(++A1,A3,ABS(-2*A1),NEG(A1+--A2),-1*A3,B1:D3)+65";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(137.0, value.asDouble());
  }

  @Test
  public void unaryOperator_test10(){
    String raw = "=SUM(++A1,A3,ABS(-2*A1)+NEG(A1+A2),-1*A3,B1:D3)+65";
    Expression expression = ExpressionParser.convertExpression(raw);

    CellValue value = expression.evaluate();
    assertEquals(136.0, value.asDouble());
  }
}
