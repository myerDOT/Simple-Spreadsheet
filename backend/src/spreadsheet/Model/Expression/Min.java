package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.*;

public class Min extends OperationExpression {
  public Min(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);

    OptionalDouble min = evaluationOperands.stream()
        .map(Expression::evaluate)
        .filter(CellValue::nonEmpty)
        .map(CellValue::asDouble)
        .mapToDouble(Double::doubleValue)
        .min();

    if (min.isEmpty()) {
      return new CellValue(0);
    }

    return new CellValue(min.getAsDouble());
  }

  @Override
  public String toString() {
    return "MIN(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
