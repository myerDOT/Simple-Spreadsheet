package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellGroup;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;

import java.util.List;
import java.util.Objects;

public class Sum extends OperationExpression {
  public Sum(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);

    return new CellValue(
        evaluationOperands.stream()
            .map(Expression::evaluate)
            .map(CellValue::asDouble)
            .filter(Objects::nonNull)
            .mapToDouble(Double::doubleValue)
            .sum()
    );
  }

  @Override
  public String toString() {
    return "SUM(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
