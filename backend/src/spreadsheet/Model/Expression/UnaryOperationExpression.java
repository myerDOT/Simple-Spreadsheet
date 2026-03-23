package spreadsheet.Model.Expression;

import java.util.List;

public abstract class UnaryOperationExpression implements Expression {
  final ExpressionType expressionType;
  final Expression operand;

  public UnaryOperationExpression(ExpressionType expressionType, Expression operand) {
    this.expressionType = expressionType;
    this.operand = operand;
  }

  @Override
  public void addOperand(Expression... operands) {
    throw new ExpressionException("Cannot add operand to unary operation expression");
  }

  @Override
  public List<Expression> getOperands() {
    return List.of(operand);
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

    UnaryOperationExpression e = (UnaryOperationExpression) o;
    return expressionType == e.expressionType && operand.equals(e.operand);
  }
}
