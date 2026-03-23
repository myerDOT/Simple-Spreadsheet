package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

public class Multiplication extends OperationExpression {
  public Multiplication(Expression... operands) {
    super(ExpressionType.ARITHMETIC, operands);
  }

  @Override
  public CellValue evaluate() {
    if (operands.isEmpty()) {
      throw new IllegalArgumentException("Attempt to perform arithmetic operation with too little operands");
    }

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
            .reduce(1.0, (a, b) -> a*b));
  }

  @Override
  public String toString() {
    return String.join("*", operands.stream().map((Object::toString)).toList());
  }
}
