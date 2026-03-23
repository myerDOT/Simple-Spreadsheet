package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Abs extends UnaryOperationExpression {
  public Abs(Expression operand) {
    super(ExpressionType.UNARY, operand);
  }

  @Override
  public CellValue evaluate() {
    return new CellValue(Math.abs(operand.evaluate().asDouble()));
  }

  @Override
  public String toString() {
    return "ABS(" + operand.toString() + ")";
  }
}
