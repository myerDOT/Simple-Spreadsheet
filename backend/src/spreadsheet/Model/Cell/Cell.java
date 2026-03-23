package spreadsheet.Model.Cell;

import spreadsheet.Model.CellCoord;
import spreadsheet.Model.Expression.CellComponentExpression;
import spreadsheet.Model.Expression.Expression;
import spreadsheet.Model.Expression.Terminal;

import java.util.ArrayList;
import java.util.List;

public class Cell implements CellComponent {
  private CellValue cellValue = null;
  private Expression expression = null;

  private final List<CellComponent> dependants = new ArrayList<>();

  public Cell(CellCoord cellCoord, CellValue cellValue) {
    this.cellValue = cellValue;
  }

  public Cell(Expression expression) {
    this.expression = expression;
    this.cellValue = expression.evaluate();
  }

  @Override
  public void add(CellCoord cellCoord) {
    throw new UnsupportedOperationException("Cannot add to non cell group component");
  }

  @Override
  public void remove(CellCoord cellCoord) {
    throw new UnsupportedOperationException("Cannot remove from non cell group component");
  }

  @Override
  public void addDependant(CellComponent cell) {
    if (!dependants.contains(cell)) {
      dependants.add(cell);
    }
  }

  @Override
  public List<CellComponent> getDependants() {
    return dependants;
  }

  @Override
  public void removeDependant(CellComponent cell) {
    dependants.remove(cell);
  }

  @Override
  public void clearDependants() {
    dependants.clear();
  }

  @Override
  public void notifyObservers() {
    for (CellComponent cellComponent : dependants) {
      cellComponent.update();
      cellComponent.notifyObservers();
    }
  }

  @Override
  public void update() {
    if (expression != null) {
      this.cellValue = expression.evaluate();
    }
  }

  public CellValue getCellValue() {
    return cellValue;
  }

  public void setCellValue(CellValue cellValue) {
    this.expression = null;
    this.cellValue = cellValue;
    recursivelyRemoveSelfAsDependant(dependants, this);
    notifyObservers();
  }

  public Expression getExpression() {
    return expression;
  }

  public Expression setExpression(Expression expression) {
    this.expression = expression;
    this.cellValue = expression.evaluate();


    recursivelySetDependants(expression.getOperands(), this);

    notifyObservers();
    return this.expression;
  }

  private static void recursivelySetDependants(List<Expression> operands, CellComponent cc) {
    for (Expression operand : operands) {
      if (operand instanceof CellComponentExpression cellComponentExpression) {
        CellComponent referencedCell = cellComponentExpression.getCellComponent();
        referencedCell.addDependant(cc);
      } else if (!(operand instanceof Terminal)){
        recursivelySetDependants(operand.getOperands(), cc);
      }
    }
  }

  private static void recursivelyRemoveSelfAsDependant(List<CellComponent> dependants, CellComponent cc) {
    for (CellComponent dependant : dependants) {
      dependant.removeDependant(cc);
      recursivelyRemoveSelfAsDependant(dependant.getDependants(), cc);
    }
  }
}
