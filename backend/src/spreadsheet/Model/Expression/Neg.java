package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Neg extends UnaryOperationExpression {
  public Neg(Expression operand) {
    super(ExpressionType.UNARY, operand);
  }

  @Override
  public CellValue evaluate() {
    return new CellValue(operand.evaluate().asDouble() * -1.0);
  }

  @Override
  public String toString() {
    return "NEG(" + operand.toString() + ")";
  }
}
