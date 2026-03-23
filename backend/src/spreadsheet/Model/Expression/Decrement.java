package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Decrement extends UnaryOperationExpression {
  public Decrement(Expression operand) {
    super(ExpressionType.UNARY, operand);
  }

  @Override
  public CellValue evaluate() {
    return new CellValue(operand.evaluate().asDouble() - 1.0);
  }

  @Override
  public String toString() {
    return "--" + operand.toString();
  }
}
