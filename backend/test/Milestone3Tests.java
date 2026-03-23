import org.junit.jupiter.api.Test;
import spreadsheet.Model.Cell.CellValue;
import spreadsheet.Model.CellRepository;
import spreadsheet.Model.Parser.ExpressionParser;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Milestone3Tests {

  /* ---------- helpers ---------- */

  private CellRepository freshRepo() {
    CellRepository.resetInstance();
    return CellRepository.getInstance();
  }

  private void num(CellRepository repo, int row, int col, double value) {
    repo.getReferenceCell(row, col).setCellValue(new CellValue(value));
  }

  private void expr(CellRepository repo, int row, int col, String expression) {
    repo.getReferenceCell(row, col).setExpression(ExpressionParser.convertExpression(expression));
  }

  private double value(CellRepository repo, int row, int col) {
    return repo.getReferenceCell(row, col).getCellValue().asDouble();
  }

  /* =========================================================
     15 observer tests
     Each "referring cell" expression includes:
     - at least one cell group
     - at least one individual cell reference
     ========================================================= */

  @Test // 1
  public void observer_sumRangeAndSingleCell_updatesWhenSingleCellChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 2);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 4);  // B1

    expr(repo, 0, 2, "=SUM(A1:A3,B1)"); // C1

    assertEquals(10.0, value(repo, 0, 2));

    num(repo, 0, 1, 10); // B1 changes
    assertEquals(16.0, value(repo, 0, 2));
  }

  @Test // 2
  public void observer_sumRangeAndSingleCell_updatesWhenRangeMemberChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 2);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 4);  // B1

    expr(repo, 0, 2, "=SUM(A1:A3,B1)"); // C1

    assertEquals(10.0, value(repo, 0, 2));

    num(repo, 1, 0, 20); // A2 changes
    assertEquals(28.0, value(repo, 0, 2));
  }

  @Test // 3
  public void observer_mixedArithmeticAggregate_updatesWhenDirectSingleReferenceChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 2);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 2);  // B1
    num(repo, 0, 2, 4);  // C1

    expr(repo, 0, 3, "=B1*SUM(A1:A3,C1)"); // D1

    assertEquals(20.0, value(repo, 0, 3));

    num(repo, 0, 1, 3); // B1 changes
    assertEquals(30.0, value(repo, 0, 3));
  }

  @Test // 4
  public void observer_mixedArithmeticAggregate_updatesWhenGroupedReferenceChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 2);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 2);  // B1
    num(repo, 0, 2, 4);  // C1

    expr(repo, 0, 3, "=B1*SUM(A1:A3,C1)"); // D1

    assertEquals(20.0, value(repo, 0, 3));

    num(repo, 2, 0, 10); // A3 changes
    assertEquals(34.0, value(repo, 0, 3));
  }

  @Test // 5
  public void observer_minRangeAndSingleCell_updatesWhenNewMinimumAppears() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 5);  // A1
    num(repo, 1, 0, 6);  // A2
    num(repo, 2, 0, 7);  // A3
    num(repo, 0, 1, 8);  // B1

    expr(repo, 0, 2, "=MIN(A1:A3,B1)"); // C1

    assertEquals(5.0, value(repo, 0, 2));

    num(repo, 0, 1, 1); // B1 becomes the new min
    assertEquals(1.0, value(repo, 0, 2));
  }

  @Test // 6
  public void observer_maxRangeAndSingleCell_updatesWhenNewMaximumAppears() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 5);  // A1
    num(repo, 1, 0, 6);  // A2
    num(repo, 2, 0, 7);  // A3
    num(repo, 0, 1, 4);  // B1

    expr(repo, 0, 2, "=MAX(A1:A3,B1)"); // C1

    assertEquals(7.0, value(repo, 0, 2));

    num(repo, 0, 1, 10); // B1 becomes the new max
    assertEquals(10.0, value(repo, 0, 2));
  }

  @Test // 7
  public void observer_medianWithRangeAndCells_updatesCorrectly() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);    // A1
    num(repo, 1, 0, 100);  // A2
    num(repo, 2, 0, 3);    // A3
    num(repo, 0, 1, 4);    // B1
    num(repo, 0, 2, 5);    // C1

    expr(repo, 0, 3, "=MEDIAN(A1:A3,B1,C1)"); // D1

    assertEquals(4.0, value(repo, 0, 3));

    num(repo, 1, 0, 2); // A2 changes
    assertEquals(3.0, value(repo, 0, 3));
  }

  @Test // 8
  public void observer_countWithRangeAndSingleCell_updatesWhenEmptyCellBecomesNumeric() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    repo.getReferenceCell(1, 0).setCellValue(null); // A2 empty
    num(repo, 2, 0, 3); // A3
    num(repo, 0, 1, 5); // B1

    expr(repo, 0, 2, "=COUNT(A1:A3,B1)"); // C1

    assertEquals(3.0, value(repo, 0, 2));

    num(repo, 1, 0, 10); // A2 becomes numeric
    assertEquals(4.0, value(repo, 0, 2));
  }

  @Test // 9
  public void observer_multiLevelChain_propagatesFromMixedReferenceFormula() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    num(repo, 1, 0, 2); // A2
    num(repo, 2, 0, 3); // A3
    num(repo, 0, 2, 4); // C1

    expr(repo, 0, 1, "=SUM(A1:A3,C1)"); // B1
    expr(repo, 0, 3, "=B1*2");          // D1

    assertEquals(10.0, value(repo, 0, 1));
    assertEquals(20.0, value(repo, 0, 3));

    num(repo, 0, 2, 10); // C1 changes
    assertEquals(16.0, value(repo, 0, 1));
    assertEquals(32.0, value(repo, 0, 3));
  }

  @Test // 10
  public void observer_replacingFormula_detachesOldDependenciesAndAttachesNewOnes() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    num(repo, 1, 0, 2); // A2
    num(repo, 0, 2, 3); // C1
    num(repo, 0, 3, 4); // D1
    num(repo, 1, 3, 5); // D2
    num(repo, 0, 4, 6); // E1

    expr(repo, 0, 1, "=SUM(A1:A2,C1)"); // B1
    assertEquals(6.0, value(repo, 0, 1));

    expr(repo, 0, 1, "=SUM(D1:D2,E1)"); // B1 replaced
    assertEquals(15.0, value(repo, 0, 1));

    num(repo, 0, 0, 100); // old dependency should no longer matter
    assertEquals(15.0, value(repo, 0, 1));

    num(repo, 1, 3, 50); // new dependency should update
    assertEquals(60.0, value(repo, 0, 1));
  }

  @Test // 11
  public void observer_overwritingFormulaWithValue_breaksOldDependencyChain() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 2); // A1
    num(repo, 1, 0, 3); // A2
    num(repo, 0, 2, 4); // C1

    expr(repo, 0, 1, "=SUM(A1:A2,C1)"); // B1
    expr(repo, 0, 3, "=B1+1");          // D1

    assertEquals(9.0, value(repo, 0, 1));
    assertEquals(10.0, value(repo, 0, 3));

    repo.getReferenceCell(0, 1).setCellValue(new CellValue(50)); // B1 becomes constant
    assertEquals(51.0, value(repo, 0, 3));

    num(repo, 0, 0, 100);
    num(repo, 1, 0, 200);
    num(repo, 0, 2, 300);

    assertEquals(51.0, value(repo, 0, 3));
  }

  @Test // 12
  public void observer_overwritingValueWithFormula_createsNewDependencies() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 2); // A1
    num(repo, 1, 0, 3); // A2
    num(repo, 0, 3, 4); // D1

    num(repo, 0, 1, 5); // B1 initially constant
    expr(repo, 0, 2, "=B1+1"); // C1

    assertEquals(6.0, value(repo, 0, 2));

    expr(repo, 0, 1, "=SUM(A1:A2,D1)"); // B1 now depends on range + single cell
    assertEquals(9.0, value(repo, 0, 1));
    assertEquals(10.0, value(repo, 0, 2));

    num(repo, 0, 3, 10); // D1 changes
    assertEquals(15.0, value(repo, 0, 1));
    assertEquals(16.0, value(repo, 0, 2));
  }

  @Test // 13
  public void observer_oneChange_updatesMultipleDependentsThatUseRangeAndSingleCell() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    num(repo, 1, 0, 2); // A2
    num(repo, 0, 2, 3); // C1

    expr(repo, 0, 3, "=SUM(A1:A2,C1)");   // D1
    expr(repo, 1, 3, "=MAX(A1:A2,C1)+1"); // D2

    assertEquals(6.0, value(repo, 0, 3));
    assertEquals(4.0, value(repo, 1, 3));

    num(repo, 0, 2, 10); // C1 changes
    assertEquals(13.0, value(repo, 0, 3));
    assertEquals(11.0, value(repo, 1, 3));
  }

  @Test // 14
  public void observer_formulaUsingDirectCellPlusGroupedCells_updatesWhenDirectCellChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    num(repo, 1, 0, 2); // A2
    num(repo, 2, 0, 3); // A3
    num(repo, 0, 1, 4); // B1

    expr(repo, 0, 2, "=A3+SUM(A1:A2,B1)"); // C1

    assertEquals(10.0, value(repo, 0, 2));

    num(repo, 2, 0, 10); // A3 changes
    assertEquals(17.0, value(repo, 0, 2));
  }

  @Test // 15
  public void observer_divisionWithMixedAggregates_updatesWhenDenominatorChanges() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 2); // A1
    num(repo, 1, 0, 4); // A2
    num(repo, 0, 1, 6); // B1
    num(repo, 0, 2, 1); // C1
    num(repo, 1, 2, 2); // C2
    num(repo, 0, 3, 3); // D1

    expr(repo, 0, 4, "=SUM(A1:A2,B1)/MAX(C1:C2,D1)"); // E1

    assertEquals(4.0, value(repo, 0, 4));

    num(repo, 1, 2, 6); // C2 changes -> denominator changes
    assertEquals(2.0, value(repo, 0, 4));
  }

  /* =========================================================
     Aggregate operator tests (MAX / MIN / MEDIAN)
     ========================================================= */

  @Test
  public void aggregate_maxSupportsRangeCellAndLiteral() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 7);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 10); // B1

    expr(repo, 0, 2, "=MAX(A1:A3,B1,20)"); // C1
    assertEquals(20.0, value(repo, 0, 2));
  }

  @Test
  public void aggregate_minSupportsRangeCellAndLiteral() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 7);  // A2
    num(repo, 2, 0, 3);  // A3
    num(repo, 0, 1, 10); // B1

    expr(repo, 0, 2, "=MIN(A1:A3,B1,-2)"); // C1
    assertEquals(-2.0, value(repo, 0, 2));
  }

  @Test
  public void aggregate_medianOddOperandCount_returnsMiddleValue() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 9); // A1
    num(repo, 1, 0, 1); // A2
    num(repo, 2, 0, 7); // A3
    num(repo, 0, 1, 5); // B1
    num(repo, 0, 2, 3); // C1

    expr(repo, 0, 3, "=MEDIAN(A1:A3,B1,C1)"); // D1
    assertEquals(5.0, value(repo, 0, 3));
  }

  @Test
  public void aggregate_medianEvenOperandCount_averagesTwoMiddleValues() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1); // A1
    num(repo, 1, 0, 9); // A2
    num(repo, 0, 1, 3); // B1
    num(repo, 1, 1, 7); // B2

    expr(repo, 0, 2, "=MEDIAN(A1:A2,B1,B2)"); // C1
    assertEquals(5.0, value(repo, 0, 2));
  }

  /* =========================================================
     10 unary tests
     Each one includes unary + aggregate + arithmetic,
     and uses both cell + group references.
     ========================================================= */

  @Test // 1
  public void unary_increment_withAggregateAndArithmetic() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 10); // A1
    num(repo, 0, 1, 1);  // B1
    num(repo, 1, 1, 2);  // B2
    num(repo, 0, 2, 3);  // C1

    expr(repo, 0, 3, "=++A1+SUM(B1:B2,C1)"); // D1
    assertEquals(17.0, value(repo, 0, 3));
  }

  @Test // 2
  public void unary_decrement_withAggregateAndArithmetic() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 10); // A1
    num(repo, 0, 1, 4);  // B1
    num(repo, 1, 1, 9);  // B2
    num(repo, 2, 1, 1);  // B3
    num(repo, 0, 2, 5);  // C1

    expr(repo, 0, 3, "=--A1+MAX(B1:B3,C1)"); // D1
    assertEquals(18.0, value(repo, 0, 3));
  }

  @Test // 3
  public void unary_abs_overArithmetic_plusMinAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 4);  // A1
    num(repo, 1, 0, 10); // A2
    num(repo, 0, 1, 7);  // B1
    num(repo, 1, 1, 3);  // B2
    num(repo, 0, 2, 5);  // C1

    expr(repo, 0, 3, "=ABS(A1-A2)+MIN(B1:B2,C1)"); // D1
    assertEquals(9.0, value(repo, 0, 3));
  }

  @Test // 4
  public void unary_neg_overArithmetic_plusSumAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 10); // A1
    num(repo, 1, 0, 30); // A2
    num(repo, 0, 1, 1);  // B1
    num(repo, 1, 1, 2);  // B2
    num(repo, 0, 2, 3);  // C1

    expr(repo, 0, 3, "=NEG(A1-A2)+SUM(B1:B2,C1)"); // D1
    assertEquals(26.0, value(repo, 0, 3));
  }

  @Test // 5
  public void unary_nestedAbsAndNeg_plusMedianAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 2); // A1
    num(repo, 1, 0, 7); // A2
    num(repo, 0, 1, 1); // B1
    num(repo, 1, 1, 9); // B2
    num(repo, 2, 1, 5); // B3
    num(repo, 0, 2, 3); // C1
    num(repo, 0, 3, 7); // D1

    expr(repo, 0, 4, "=ABS(NEG(A1-A2))+MEDIAN(B1:B3,C1,D1)"); // E1
    assertEquals(10.0, value(repo, 0, 4));
  }

  @Test // 6
  public void unary_increment_timesMinAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 4); // A1
    num(repo, 0, 1, 3); // B1
    num(repo, 1, 1, 8); // B2
    num(repo, 0, 2, 5); // C1

    expr(repo, 0, 3, "=++A1*MIN(B1:B2,C1)"); // D1
    assertEquals(15.0, value(repo, 0, 3));
  }

  @Test // 7
  public void unary_neg_appliedToAggregateResult_thenAddsCell() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 1);  // A1
    num(repo, 1, 0, 2);  // A2
    num(repo, 0, 1, 3);  // B1
    num(repo, 0, 2, 10); // C1

    expr(repo, 0, 3, "=NEG(SUM(A1:A2,B1))+C1"); // D1
    assertEquals(4.0, value(repo, 0, 3));
  }

  @Test // 8
  public void unary_abs_ofAggregateMinusCell_thenAddsAnotherCell() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 2);  // A1
    num(repo, 1, 0, 3);  // A2
    num(repo, 0, 1, 4);  // B1
    num(repo, 0, 2, 20); // C1
    num(repo, 0, 3, 1);  // D1

    expr(repo, 0, 4, "=ABS(SUM(A1:A2,B1)-C1)+D1"); // E1
    assertEquals(12.0, value(repo, 0, 4));
  }

  @Test // 9
  public void unary_decrement_insideParentheses_withMaxAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 8); // A1
    num(repo, 0, 1, 2); // B1
    num(repo, 1, 1, 6); // B2
    num(repo, 0, 2, 5); // C1

    expr(repo, 0, 3, "=(--A1*2)+MAX(B1:B2,C1)"); // D1
    assertEquals(20.0, value(repo, 0, 3));
  }

  @Test // 10
  public void unary_negOfAbs_plusSumAggregate() {
    CellRepository repo = freshRepo();

    num(repo, 0, 0, 9); // A1
    num(repo, 1, 0, 4); // A2
    num(repo, 0, 1, 1); // B1
    num(repo, 1, 1, 2); // B2
    num(repo, 0, 2, 3); // C1

    expr(repo, 0, 3, "=NEG(ABS(A1-A2))+SUM(B1:B2,C1)"); // D1
    assertEquals(1.0, value(repo, 0, 3));
  }
}