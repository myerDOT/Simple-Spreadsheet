package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.CellValue;

import java.util.List;
import java.util.Objects;

public class Terminal implements Expression {
  private final CellValue cellValue;

  public Terminal(CellValue cellValue) {
    this.cellValue = cellValue;
  }

  @Override
  public CellValue evaluate() {
    return this.cellValue;
  }

  @Override
  public void addOperand(Expression... expressions) {
    throw new ExpressionException("Cannot add operand to terminal node");
  }

  @Override
  public List<Expression> getOperands() {
    return List.of(this);
  }

  @Override
  public ExpressionType getExpressionType() {
    return ExpressionType.TERMINAL;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }

    if (o == null || getClass() != o.getClass()) {
      return false;
    }

    Terminal t = (Terminal) o;
    return Objects.equals(cellValue.asDouble(), t.cellValue.asDouble());
  }

  @Override
  public String toString() {
    return cellValue.toString();
  }
}
