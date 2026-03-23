package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.*;

public class Max extends OperationExpression {
  public Max(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);

    OptionalDouble min = evaluationOperands.stream()
        .map(Expression::evaluate)
        .map(CellValue::asDouble)
        .filter(Objects::nonNull)
        .mapToDouble(Double::doubleValue)
        .max();

    if (min.isEmpty()) {
      throw new ExpressionException("Uhh something happened");
    }

    return new CellValue(min.getAsDouble());
  }

  @Override
  public String toString() {
    return "MAX(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
