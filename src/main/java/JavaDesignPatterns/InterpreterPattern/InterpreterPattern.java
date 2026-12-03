package JavaDesignPatterns.InterpreterPattern;

/*
Interpreter Design Pattern (Category: Behavioral)
Demonstrates defining a grammatical representation for a simple arithmetic expression
language (variables, numeric constants, addition, subtraction, multiplication) along
with an interpreter that evaluates abstract syntax trees against a variable Context.

Hint =>
1. Define an Abstract Expression interface (Expression) with an interpret(Map<String, Integer> context) method.
2. Create Terminal Expressions (NumberExpression and VariableExpression) representing leaf values.
3. Create Non-Terminal Expressions (AddExpression, SubtractExpression, MultiplyExpression) combining sub-expressions.
4. Build an abstract syntax tree representing a formula such as "(x + y) * (z - 2)".
5. In main, evaluate the same expression tree under multiple variable contexts and display results.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.HashMap;
import java.util.Map;

// Abstract Expression interface declaring the interpret operation
interface Expression {
    // Evaluates this expression node using the provided variable context
    int interpret(Map<String, Integer> context);
}

// Terminal Expression representing a literal integer constant
class NumberExpression implements Expression {
    // Constant numeric value
    private final int value;

    // Initializes the literal number node
    public NumberExpression(int value) {
        this.value = value;
    }

    // Returns the constant value directly
    @Override
    public int interpret(Map<String, Integer> context) {
        return value;
    }
}

// Terminal Expression representing a named variable looked up in the context
class VariableExpression implements Expression {
    // Name of the variable (e.g., "x", "y")
    private final String name;

    // Initializes the variable node with its identifier
    public VariableExpression(String name) {
        this.name = name;
    }

    // Retrieves the variable's integer value from the context map
    @Override
    public int interpret(Map<String, Integer> context) {
        if (!context.containsKey(name)) {
            throw new IllegalArgumentException("Variable not defined in context: " + name);
        }
        return context.get(name);
    }
}

// Non-Terminal Expression representing binary addition (left + right)
class AddExpression implements Expression {
    // Left operand expression
    private final Expression left;
    // Right operand expression
    private final Expression right;

    // Combines left and right sub-expressions for addition
    public AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    // Evaluates both operands and returns their sum
    @Override
    public int interpret(Map<String, Integer> context) {
        return left.interpret(context) + right.interpret(context);
    }
}

// Non-Terminal Expression representing binary subtraction (left - right)
class SubtractExpression implements Expression {
    // Left operand expression
    private final Expression left;
    // Right operand expression
    private final Expression right;

    // Combines left and right sub-expressions for subtraction
    public SubtractExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    // Evaluates both operands and returns their difference
    @Override
    public int interpret(Map<String, Integer> context) {
        return left.interpret(context) - right.interpret(context);
    }
}

// Non-Terminal Expression representing binary multiplication (left * right)
class MultiplyExpression implements Expression {
    // Left operand expression
    private final Expression left;
    // Right operand expression
    private final Expression right;

    // Combines left and right sub-expressions for multiplication
    public MultiplyExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    // Evaluates both operands and returns their product
    @Override
    public int interpret(Map<String, Integer> context) {
        return left.interpret(context) * right.interpret(context);
    }
}

// Main class demonstrating the Interpreter Design Pattern
public class InterpreterPattern {
    public static void main(String[] args) {
        // Build the Abstract Syntax Tree for the arithmetic expression: (x + y) * (z - 2)
        Expression xPlusY = new AddExpression(
                new VariableExpression("x"),
                new VariableExpression("y")
        );
        Expression zMinusTwo = new SubtractExpression(
                new VariableExpression("z"),
                new NumberExpression(2)
        );
        Expression formula = new MultiplyExpression(xPlusY, zMinusTwo);

        // Evaluate the expression tree with the first variable context: x=4, y=6, z=7
        Map<String, Integer> context1 = new HashMap<>();
        context1.put("x", 4);
        context1.put("y", 6);
        context1.put("z", 7);
        int result1 = formula.interpret(context1);
        System.out.println("Expression: (x + y) * (z - 2)");
        System.out.println("Context 1 " + context1 + " => Result: " + result1);

        // Re-evaluate the exact same syntax tree with a second context: x=10, y=5, z=5
        Map<String, Integer> context2 = new HashMap<>();
        context2.put("x", 10);
        context2.put("y", 5);
        context2.put("z", 5);
        int result2 = formula.interpret(context2);
        System.out.println("Context 2 " + context2 + " => Result: " + result2);
    }
}
