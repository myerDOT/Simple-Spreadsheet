# Milestone 1
Expression:

The `OperationExpression` abstract class serves to reduce code duplication by allowing the logic for `addOperand`, `getOperands`, and the backing storage for those operands to only be written once.
Thus, the arithmetic expressions are subclasses of `OperationExpression`, but the `Terminal` class is not, since it does not need to actually have a list of operands (since there is only one value).
`Terminal` still implements `Expression` to support the composite design structure, so `addOperand` throws a runtime exception (since it does not make sense to add operands to a terminal node) and 
`getOperands` simply returns the value of the terminal node. 
`ExpressionFactory` serves as a mapping from an operation token to a `Supplier<Expression>` to create the appropriate expression. This is extensible because new operations can simply be added to the mapping. 

I used generative AI to generate a comprehensive set of tests for each feature before writing the implementation details of that feature. I started with simple constant evaluation (terminal nodes) 
and then went on to simple arithmetic. This allowed me to refactor while catching regressions.

# Milestone 2

`CellComponent`, `CellGroup`, and `Cell` were designed according to the instructions, with `CellComponent` being an interface containing `add` and `remove` methods. I chose to hold `CellCoord`
in `CellGroup` because `CellRepository` maps `CellCoord` to `Cell`, and a `Cell` would not dynamically update.
Currently, cell references in expressions are being evaluated down to a `Cell` object before being wrapped in a `CellComponentExpression` (this sounds like it will be a problem later on, but that is a milestone 3 problem)
`CellComponentExpression` was created as a wrapper for `CellComponent`s in `Expression`s. It also stores the string representation, which is added during object creation. 
Since cell groups only make sense as the operand of an aggregate expression, each aggregate operation "resolves" its operands at evaluation time using the `resolveOperands` static method 
in `CellComponentExpression`. This expands any `CellGroup`s to their corresponding cell values and wraps them in `Terminal`. This does not overwrite the actual operands of the `Expression`, as that needs to be 
kept for the purpose of string conversion. I chose to not allow calling `evaluate` on a `CellComponentExpression` wrapping a `CellGroup`, instead throwing an error. `getOperands` wraps the cell values in `Terminal`s and returns a list of them.

Code was added to classes from milestone 1 to support the implementation of `expressionToString`. The conversion to string was done recursively, so each
expression type implemented its own `toString`.
All other code written in milestone 2 was simply an extension of the already existing `Expression` framework from milestone one. The new aggregate operators were implemented as new subclasses of 
`OperationExpression` and then added to `ExpressionFactory`. 

# Milestone 3
Aside for fixes that did not have to do with the implementation of Observer or the new operators, very little of 
milestone 2 was changed. The parser was extended to support unary operators, `Cell` was updated to support the Observer 
pattern, but no structural changes were made to the milestone 2 code.

It is pretty clear to see how the Observer pattern would be a good fit for our use case, or at least a derivative of it. 
Instead of calling them subjects and observers, I simply called them "dependants", since our observers and subjects are 
same object. Since expressions are the only places that can contain references, it is sufficient
to hook into `setExpression` and handle dependants there. Upon a `setExpression` call, dependants are recursively 
set (so cases with nested dependants are handled properly). When `setCellValue` is set, the cell recursively deregisters itself


To implement unary operators, I created a new abstract class `UnaryOperationExpression`. These expressions
do not take a variable number of operands as a parameter and instead simply take one operand. This also comes 
with a `UnaryExpressionFactory` to create these expressions. This distinction between unary operators and typical 
operators with a variable number of operands made logical sense to have two factories. 