package spreadsheet.Model.Expression;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

public abstract class OperationExpression implements Expression {
  final ExpressionType expressionType;
  final List<Expression> operands = new ArrayList<>();

  public OperationExpression(ExpressionType expressionType, Expression... operands) {
    this.expressionType = expressionType;
    this.operands.addAll(List.of(operands));
  }

  @Override
  public void addOperand(Expression... operands) {
    this.operands.addAll(List.of(operands));
  }

  @Override
  public List<Expression> getOperands() {
    return operands;
  }

  @Override
  public ExpressionType getExpressionType() {
    return expressionType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }

    if (o == null || getClass() != o.getClass()) {
      return false;
    }

    OperationExpression e = (OperationExpression) o;
    return expressionType == e.expressionType && operands.equals(e.operands);
  }
}
