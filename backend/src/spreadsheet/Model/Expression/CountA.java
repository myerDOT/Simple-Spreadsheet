package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.List;

public class CountA extends OperationExpression {
  public CountA(Expression... operands) {
    super(ExpressionType.AGGREGATE, operands);
  }

  @Override
  public CellValue evaluate() {
    List<Expression> evaluationOperands = CellComponentExpression.resolveOperands(operands);
    return new CellValue((double) evaluationOperands.stream().filter(e -> !e.evaluate().isEmpty()).count());
  }

  @Override
  public String toString() {
    return "COUNTA(" + String.join(",", operands.stream().map((Object::toString)).toList()) + ")";
  }
}
