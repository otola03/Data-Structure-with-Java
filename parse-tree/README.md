# Parse Tree

This directory contains two Java files: `Expression.java` and `ParseTree.java`.

## Expression.java

This file provides functionality to convert mathematical expressions between infix and postfix notations.

- **`infix2Postfix(String infix)`**: Converts an infix expression string to its postfix equivalent.
- **`postfix2Infix(String postfix)`**: Converts a postfix expression string back to its infix equivalent.
- It includes helper methods for checking operator precedence and validating the syntax of infix expressions.
- A simple stack implementation, `StackLL`, is included, which is built upon `java.util.LinkedList`.

## ParseTree.java

This file implements a parse tree for mathematical expressions. The tree can be built from an infix expression string and used to evaluate the expression.

- **`buildTree(String expression)`**: Constructs a parse tree from a given infix expression.
- **`eval()`**: Evaluates the expression represented by the tree using a recursive approach.
- **`iterativeEval()`**: Evaluates the expression using an iterative approach with a custom stack implementation.
- **`toString()`**: Returns the original infix notation from the tree.
- **`toPostfixString()`**: Returns the postfix notation of the expression from the tree.
- It contains inner classes for the `Node` of the tree, as well as `DoubleStack` and `NodeStack` for the iterative evaluation.