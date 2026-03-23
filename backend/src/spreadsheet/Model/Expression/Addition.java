package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Addition extends OperationExpression {
  public Addition(Expression... operands) {
    super(ExpressionType.ARITHMETIC, operands);
  }

  @Override
  public CellValue evaluate() {
    return new CellValue(
        operands.stream()
            .map(Expression::evaluate)
            .map(CellValue::asDouble)
            .mapToDouble(v -> {
              if (v == null) {
                throw new IllegalArgumentException("Attempt to perform arithmetic operation on non-numeric cell");
              }
              return v;
            })
            .sum()
    );
  }

  @Override
  public String toString() {
    return String.join("+", operands.stream().map((Object::toString)).toList());
  }
}
