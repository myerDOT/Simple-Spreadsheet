package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.List;
import java.util.OptionalDouble;

public class Average extends OperationExpression {
  public Average(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);
    OptionalDouble average = evaluationOperands.stream()
        .map(Expression::evaluate)
        .filter(CellValue::nonEmpty)
        .mapToDouble(CellValue::asDouble)
        .average();
    if (average.isEmpty()) {
      throw new ExpressionException("Cannot take average of blank cells");
    }
    return new CellValue(average.getAsDouble());
  }

  @Override
  public String toString() {
    return "AVE(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
