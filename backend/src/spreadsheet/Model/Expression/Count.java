package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.List;

public class Count extends OperationExpression {
  public Count(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);
    return new CellValue((double) evaluationOperands.size());
  }

  @Override
  public String toString() {
    return "COUNT(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
