package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellValue;

import java.util.List;
import java.util.Objects;

public class Median extends OperationExpression {
  public Median(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }
  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);
    List<Double> sortedValues = evaluationOperands.stream()
        .map(Expression::evaluate)
        .filter(CellValue::nonEmpty)
        .map(CellValue::asDouble)
        .sorted()
        .toList();

    if (sortedValues.isEmpty()) {
      throw new ExpressionException("Cannot take median of blank cells");
    }
    int size = sortedValues.size();
    if (size % 2 == 1) {
      return new CellValue(sortedValues.get(size / 2));
    } else {
      double left = sortedValues.get(size / 2 - 1);
      double right = sortedValues.get(size / 2);
      return new CellValue((left + right) / 2.0);
    }
  }
}
