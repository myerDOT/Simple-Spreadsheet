package spreadsheet.Model.Expression;

import java.util.HashMap;
import java.util.function.Supplier;

public abstract class OperationExpressionFactory {
  private static final HashMap<String, Supplier<Expression>> expressionMap = new HashMap<>();
  static {
    expressionMap.put("+", Addition::new);
    expressionMap.put("-", Subtraction::new);
    expressionMap.put("*", Multiplication::new);
    expressionMap.put("/", Division::new);
    expressionMap.put("SUM", Sum::new);
    expressionMap.put("COUNT", Count::new);
    expressionMap.put("COUNTA", CountA::new);
    expressionMap.put("AVE", Average::new);
    expressionMap.put("MIN", Min::new);
    expressionMap.put("MAX", Max::new);
    expressionMap.put("MEDIAN", Median::new);
  }

  public static Supplier<Expression> create(String type) {
    return expressionMap.get(type);
  }
}
