package spreadsheet.Model.Expression;

import java.util.HashMap;
import java.util.function.Function;

public abstract class UnaryExpressionFactory {
  private static final HashMap<String, Function<Expression, Expression>> expressionMap = new HashMap<>();

  static {
    expressionMap.put("++", Increment::new);
    expressionMap.put("--", Decrement::new);
    expressionMap.put("ABS", Abs::new);
    expressionMap.put("NEG", Neg::new);
  }

  public static Expression create(String type, Expression operand) {
    Function<Expression, Expression> function = expressionMap.get(type);
    if (function == null) {
      throw new UnsupportedOperationException("Unknown unary operator: " + type);
    }
    return function.apply(operand);
  }
}