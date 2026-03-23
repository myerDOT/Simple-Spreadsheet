package spreadsheet.Model.Expression;

import spreadsheet.Model.Cell.Cell;
import spreadsheet.Model.Cell.CellComponent;
import spreadsheet.Model.Cell.CellGroup;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellCoord;
import spreadsheet.Model.CellRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CellComponentExpression implements Expression {
  private final CellComponent cellComponent;
  private final String stringRepresentation;

  public CellComponentExpression(CellComponent cellComponent, String stringRepresentation) {
    this.cellComponent = cellComponent;
    this.stringRepresentation = stringRepresentation;
  }

  @Override
  public CellValue evaluate() {
    if (cellComponent instanceof CellGroup) {
      throw new UnsupportedOperationException("Cannot evaluate the value of a cell group");
    }

    Cell cell = (Cell) cellComponent;
    return cell.getCellValue();
  }

  @Override
  public void addOperand(Expression... expression) {
    throw new UnsupportedOperationException("Cannot add operands to CellComponentExpression. " +
        "You probably meant to add to an instance of CellGroup");
  }

  @Override
  public List<Expression> getOperands() {
    if (cellComponent instanceof CellGroup cellGroup) {
      return cellGroup.getCellReferences().stream()
          .map(cellCoord -> CellRepository.getInstance()
              .getReferenceCell(cellCoord.getRow(), cellCoord.getCol()))
          .map(Cell::getCellValue)
          .filter(Objects::nonNull)
          .<Expression>map(Terminal::new)
          .toList();
    }
    return List.of(this);
  }

  @Override
  public ExpressionType getExpressionType() {
    return ExpressionType.TERMINAL;
  }

  public static List<Expression> resolveOperands(List<Expression> operands) {
    List<Expression> resolvedOperands = new ArrayList<>();
    for (Expression operand : operands) {
      if (operand instanceof CellComponentExpression cellComponentExpression) {
        resolvedOperands.addAll(cellComponentExpression.getOperands());
      } else {
        resolvedOperands.add(operand);
      }
    }
    return resolvedOperands.isEmpty() ? operands : resolvedOperands;
  }

  @Override
  public String toString() {
    return stringRepresentation;
  }

  public CellComponent getCellComponent() {
    return cellComponent;
  }
}
