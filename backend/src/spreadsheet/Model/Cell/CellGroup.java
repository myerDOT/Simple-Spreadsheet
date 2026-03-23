package spreadsheet.Model.Cell;

import spreadsheet.Model.CellCoord;
import spreadsheet.Model.CellRepository;

import java.util.ArrayList;
import java.util.List;

public class CellGroup implements CellComponent {
  private final List<CellCoord> cellReferences = new ArrayList<>();
  private final List<CellComponent> dependants = new ArrayList<>();

  @Override
  public void add(CellCoord cellCoord) {
    cellReferences.add(cellCoord);
    CellRepository.getInstance().getReferenceCell(cellCoord.getRow(), cellCoord.getCol()).addDependant(this);
    notifyObservers();
  }

  @Override
  public void remove(CellCoord cellCoord) {
    cellReferences.remove(cellCoord);
    CellRepository.getInstance().getReferenceCell(cellCoord.getRow(), cellCoord.getCol()).removeDependant(this);
    notifyObservers();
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

  }

  public List<CellCoord> getCellReferences() {
    return cellReferences;
  }
}
