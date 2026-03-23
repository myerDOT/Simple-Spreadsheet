package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Subtraction extends OperationExpression {
  public Subtraction(Expression... operands) {
    super(ExpressionType.ARITHMETIC, operands);
  }

  @Override
  public CellValue evaluate() {
    double result = operands.get(0).evaluate().asDouble();
    for (int i = 1; i < operands.size(); i++) {
      Double value = operands.get(i).evaluate().asDouble();
      if (value == null) {
        throw new IllegalArgumentException("Attempt to perform arithmetic operation on non-numeric cell");
      }
      result -= value;
    }
    return new CellValue(result);
  }

  @Override
  public String toString() {
    return String.join("-", operands.stream().map((Object::toString)).toList());
  }
}
