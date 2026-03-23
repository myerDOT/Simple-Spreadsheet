package spreadsheet.Model.Cell;

import spreadsheet.Model.CellCoord;

import java.util.List;

public interface CellComponent {
  void add(CellCoord cellCoord);
  void remove(CellCoord cellCoord);
  void addDependant(CellComponent cell);
  List<CellComponent> getDependants();
  void removeDependant(CellComponent cell);
  void clearDependants();
  void notifyObservers();
  void update();
}
