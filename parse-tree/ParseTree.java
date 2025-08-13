public class ParseTree {

	Node root;

	/*
	 * givenInfix indicates the given expression.
	 */
	private String givenInfix;

	enum OP {
		PLUS, TIMES, MINUS, DIVIDE
	};

	public ParseTree() {
	}

	/*
	 * The Node class contains three pointers: parent, left children, and right
	 * children.
	 * It also contains a String value called val.
	 * The constructor receives a String variable. It sets val to the given variable
	 * and all the Node pointers to null.
	 */

	private class Node {
		Node parent, left, right;
		String val;
		// Add more necessary fields and methods

		public Node(String exp) { // Modify the constructor accordingly
			this.val = exp;
			this.parent = null;
			this.left = null;
			this.right = null;
		}
	}

	/*
	 * buildTree() method:
	 * If the given expression is empty, return immediately.
	 * Set global variable givenInfix to the given expression.
	 * Call buildTreeHelper(). Pass in expression, index 0, and the last index of
	 * the expression, which is expression.length() -1.
	 * Set root = buildTreeHelper().
	 * 
	 * buildTreeHelper() method:
	 * This is a recursive method that has String exp, int l, int r as parameters. l
	 * and r indicates index of the given exp.
	 * The idea is that we find what the root node should be for each subtree using
	 * getRootIndex() method and connect left and right accordingly.
	 * Base Case:
	 * If l == r, it means that the range l and r contains only one character.
	 * Create a node with that value and return the node.
	 * If l > r, return null.
	 * 
	 * Recursive Case:
	 * If lth character and rth character of exp contains parentheses (surrounded by
	 * parentheses), count the number of parentheses with int variable, "c".
	 * Create a boolean value called "valid". valid checks if every opening brackets
	 * have closing ones.
	 * Run a for loop that iterates from i = l + 1 to i = r - 1.
	 * Each iteration, if ith character of exp contains '(', increment c by 1.
	 * Otherwise, if ')', decrement c.
	 * If c < 0, that means valid should be false. Then break out of the loop.
	 * After the loop finishes, if valid is true, return buildTreeHelper(exp, l + 1,
	 * r - 1). (Without parentheses) This allows to address things inside the
	 * parentheses first.
	 * When the range l, r is not surrounded by parentheses, create an int variable
	 * called indexOfRoot. Use getRootIndex() helper method here.
	 * Create a new Node called newRoot with the value of (indexOfRoot)th character.
	 * Set newRoot.right to buildTreeHelper(exp, indexOfRoot + 1, r).
	 * Set newRoot.left to buildTreeHelper(exp, l, indexOfRoot - 1).
	 * If newRoot.right is not null, connect it with newRoot.
	 * If newRoot.left is not null, connect it with newRoot.
	 * Lastly, return newRoot.
	 * 
	 * isOperator() method: Checks if the given character c is an operator: + - * /
	 * ^.
	 * 
	 * priority() method: Returns the priority of the given character. ^: 3, * / / :
	 * 2, + / -: 1. If not one of these, return -1.
	 * 
	 * getRootIndex() method:
	 * The method receives three parameters: String exp, int l, and int r.
	 * Create an int variable "index" with initial value of -1. This indicates the
	 * index of the operator with the lowest priority.
	 * int indexPriority: initially 0. Indicates the priority value of "index".
	 * int paran: the number of parentheses.
	 * int lastOperator: Last read operator's index.
	 * Run a for loop that iterates from l to r.
	 * Each iteration, If ith character of exp is '(', increment paran. If ')',
	 * decrement paran.
	 * Else, if ith character is operator and paran is 0: if index is negative, that
	 * means ith character is the first operator read. So, set index to i and
	 * indexPriority to priority(exp.charAt(i)).
	 * If priority of ith character is lower or equal to than indexPriority, update
	 * index to i and indexPriority to priority of that ith character.
	 * Else, if ith character is operator (regardless of the value of paran), set
	 * lastOperator to i.
	 * If index is negative after the loop, return lastOperator. Else, return index.
	 * 
	 * 
	 * eval() method: If root is null, return 0. Else, return evalHelper() method.
	 * 
	 * evalHelper() method:
	 * Receives Node root. Calculate everything in the left and right and combine
	 * them together recursively.
	 * Base case: If the value of root is an operand (Not operator), return Double
	 * version of that value.
	 * Recursive case:
	 * Make double variable, "left". Pass in root.left into evalHelper() and store
	 * it in left.
	 * Make double variable, "right". Pass in root.right into evalHelper() and store
	 * it in right.
	 * Since it is in a recursive case, root.val is an operator. So, make a char
	 * variable called operator and store root.val there.
	 * calculate using calculate() method and return it.
	 * 
	 * calculate() method:
	 * Receives two double variables and char operator.
	 * If operator is '^' return Math.pow(l, r).
	 * If '*', return l * r.
	 * If '/', return l / r.
	 * If '+', return l + r.
	 * If '-', return l - r.
	 * Return 0 if the given operator is not these.
	 * 
	 * iterativeEval() method:
	 * Create DoubleStack instance called "values". Give it a length of
	 * numberOfNodes of the tree.
	 * Create a String called "postfix", which uses iterative Postfix method.
	 * Use for loop that iterates from i = 0 to i = postfix.length() - 1.
	 * Each iteration, call ith character of postfix c.
	 * If c is not operator, push c into values.
	 * If c is an operator, store popped values in double variables b and a. By
	 * properties of the stack I made, a comes before the operator and b comes after
	 * the operator.
	 * Using calculate(), calculate (The operator is c) and store it in double
	 * variable called "res".
	 * Push res into values.
	 * After the loop is finished, create double variable called "finalResult". The
	 * top value at "values" is the final result, so store it in finalResult and
	 * return it.
	 * 
	 * toPostFixIterative() method:
	 * The idea is to use postorder traversal of the tree.
	 * Create a StringBuilder instance called sb.
	 * Create a NodeStack called stack. Give it a length of numberOfNodes of the
	 * tree.
	 * Create a Node called curr which initially points at the root.
	 * While curr is not null or stack is not empty:
	 * If curr is not null, push curr into stack and move to its left children.
	 * If curr is null, create a Node called temp. This initially points at the
	 * right node of the top node of the stack.
	 * If temp is null, that means that we have to push temp value (Because it's
	 * similar to postorder thing). Set temp to the popped node from stack.
	 * Then, append value of temp to sb. While stack is not empty and temp is the
	 * right child of the top node of the stack, do the following: Set temp to the
	 * popped node from stack and append its value to sb.
	 * If temp is not null, that means that we have to move on to the left child of
	 * temp. So, set curr to temp.
	 * 
	 * After the loop is done, return the String version of sb. (toString() from
	 * StringBuilder class).
	 * 
	 * DoubleStack class: Has darr (double array), int idx (index), and int size
	 * (size of the stack/ the number of elements).
	 * Constructor: Instantiate the array (darr) with the given length. Instantiate
	 * idx with -1 and size with 0.
	 * push(): Receives double variable d. Increment idx and add d to idxth place in
	 * darr. Increment size. (Adding)
	 * pop(): Make temporary double variable called temp and store idxth element
	 * there. Decrement idx and size. Return temp. (Removal)
	 * peek(): Returns the top element of stack. Return idxth element of darr.
	 * isEmpty(): Return true if size is 0. False othewise.
	 * 
	 * NodeStack class: Everything is the same with DoubleStack but with narr(Node
	 * array) and Node variables.
	 * 
	 * numberOfNodes() method:
	 * Counts the number of nodes in the tree.
	 * Make int variable called count with initial value of 0. This counts the
	 * number of parentheses
	 * Use for loop that iterates from i = 0 to i = givenInfix.length() - 1.
	 * Since the number of nodes of the tree does not contain parentheses, we have
	 * to count using count.
	 * If ith character of givenInfix is '(' or '), increment count.
	 * Lastly, return (the length of givenInfix - count).
	 * 
	 * toString() method:
	 * If root is null, return an empty String.
	 * Return toStringHelper and pass in root.
	 * 
	 * toStringHelper() method:
	 * Base Case:
	 * If the given root is null, return empty String.
	 * If root.left and root.right is both null, it means that root is a leaf node.
	 * Therefore, just return root.val.
	 * Recursive Case:
	 * Here, root.val is operator. Create a String variable called operator and
	 * store root.val there.
	 * Create String variables left and right. Pass in root.left into
	 * toStringHelper() and store it in left. Pass in root.right into
	 * toStringHelper() and store it in right.
	 * If root.left is operator and its priority is lower than that of operator, we
	 * need to add parentheses. Surround left with parentheses.
	 * If root.right is operator and its priority is lower than that of operator, we
	 * need to add parentheses. Surround right with parentheses.
	 * Lastly, combine left, operator, and right and return it.
	 * 
	 * toPostfixString() method:
	 * If root is null, return an empty String.
	 * Create a StringBuilder instance called sb.
	 * Pass in root and sb into toPostfixHelper() method.
	 * return String version of sb.
	 * 
	 * toPostfixStringHelper() method:
	 * Similar to postorder traversal.
	 * Receives Node root as a parameter.
	 * Base case: If root is null, return immediately. (Exit the method)
	 * Recursive case:
	 * pass in root.left and sb to toPostfixHelper().
	 * pass in root.right and sb to toPostfixHelper().
	 * append root.val into sb. (Just like postorder traversal).
	 */
	public void buildTree(String expression) {
		if (expression.isEmpty())
			return;
		givenInfix = expression;
		root = buildTreeHelper(expression, 0, expression.length() - 1);
	}

	private Node buildTreeHelper(String exp, int l, int r) {
		if (l == r) { // base case
			Node node = new Node(exp.charAt(l) + "");
			return node;
		}
		if (l > r)
			return null;
		// Recursive Case
		if (exp.charAt(l) == '(' && exp.charAt(r) == ')') { // surrounded by ()
			int c = 0;
			boolean valid = true;
			for (int i = l + 1; i < r; i++) {
				if (exp.charAt(i) == '(')
					c++;
				else if (exp.charAt(i) == ')')
					c--;
				if (c < 0) {
					valid = false;
					break;
				}
			}
			if (valid)
				return buildTreeHelper(exp, l + 1, r - 1);
		}
		int indexOfRoot = getRootIndex(exp, l, r);
		Node newRoot = new Node(exp.charAt(indexOfRoot) + "");
		newRoot.right = buildTreeHelper(exp, indexOfRoot + 1, r);
		newRoot.left = buildTreeHelper(exp, l, indexOfRoot - 1);
		if (newRoot.right != null)
			newRoot.right.parent = newRoot;
		if (newRoot.left != null)
			newRoot.left.parent = newRoot;

		return newRoot;
	}

	private int getRootIndex(String exp, int l, int r) {
		int index = -1; // index of the lowest priority
		int indexPriority = -1;
		int paran = 0;
		int lastOperator = 0;
		for (int i = l; i < r + 1; i++) {
			// System.out.println("i: " + i + "\tindex: " + index + "\tindexPriority: " +
			// indexPriority + "\tparan: " + paran);
			if (exp.charAt(i) == '(')
				++paran;
			else if (exp.charAt(i) == ')')
				--paran;
			else if (isOperator(exp.charAt(i)) && paran == 0) {
				if (index < 0) {
					index = i;
					indexPriority = priority(exp.charAt(i));
				} else if (indexPriority >= priority(exp.charAt(i))) {
					index = i;
					indexPriority = priority(exp.charAt(i));
				}
			} else if (isOperator(exp.charAt(i)))
				lastOperator = i;
		}
		if (index < 0) {
			return lastOperator;
		}
		return index;
	}

	private boolean isOperator(char c) {
		return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
	}

	private int priority(char c) {
		if (c == '^')
			return 3;
		if (c == '*' || c == '/')
			return 2;
		if (c == '+' || c == '-')
			return 1;
		return -1;
	}

	/*
	 * Evaluate the expression represented by 'root'.
	 * recursive
	 */
	public double eval() {
		if (root == null)
			return 0;
		return evalHelper(root);
	}

	private double evalHelper(Node root) {
		if (!isOperator(root.val.charAt(0)))
			return Double.parseDouble(root.val); // base case
		// Recursive Case
		double left = evalHelper(root.left);
		double right = evalHelper(root.right);
		char operator = root.val.charAt(0);
		return calculate(left, right, operator);
	}

	private double calculate(double l, double r, char operator) {
		switch (operator) {
			case '^':
				return Math.pow(l, r);
			case '*':
				return l * r;
			case '/':
				return l / r;
			case '+':
				return l + r;
			case '-':
				return l - r;
		}
		return 0.0;
	}

	/*
	 * Evaluate the expression represented by 'root'.
	 * iterative
	 */
	public double iterativeEval() {
		DoubleStack values = new DoubleStack(numberOfNodes());
		String postfix = toPostFixIterative();
		for (int i = 0; i < postfix.length(); i++) {
			char c = postfix.charAt(i);
			if (!isOperator(c)) {
				values.push(Double.parseDouble(postfix.charAt(i) + ""));
			} else {
				double b = values.pop();
				double a = values.pop();
				double res = calculate(a, b, c);
				values.push(res);
			}
		}
		double finalResult = values.peek();
		return finalResult;
	}

	private String toPostFixIterative() {
		StringBuilder sb = new StringBuilder();
		NodeStack stack = new NodeStack(numberOfNodes());
		Node curr = root;
		while (curr != null || !stack.isEmpty()) {
			if (curr != null) {
				stack.push(curr);
				curr = curr.left;
			} else {
				Node temp = stack.peek().right;
				if (temp == null) {
					temp = stack.pop();
					sb.append(temp.val);
					while (!stack.isEmpty() && temp == stack.peek().right) {
						temp = stack.pop();
						sb.append(temp.val);
					}
				} else {
					curr = temp;
				}
			}
		}
		return sb.toString();
	}

	private class DoubleStack {
		double[] darr;
		private int idx;
		private int size;

		public DoubleStack(int length) {
			darr = new double[length];
			idx = -1;
			size = 0;
		}

		public void push(double d) {
			idx++;
			darr[idx] = d;
			size++;
		}

		public double pop() {
			double temp = darr[idx];
			idx--;
			size--;
			return temp;
		}

		public double peek() {
			return darr[idx];
		}

		public boolean isEmpty() {
			return size == 0;
		}
	}

	private class NodeStack {
		Node[] narr;
		private int idx;
		private int size;

		public NodeStack(int length) {
			narr = new Node[length];
			idx = -1;
			size = 0;
		}

		public void push(Node n) {
			idx++;
			narr[idx] = n;
			size++;
		}

		public Node pop() {
			Node temp = narr[idx];
			narr[idx] = null;
			idx--;
			size--;
			return temp;
		}

		public Node peek() {
			return narr[idx];
		}

		public boolean isEmpty() {
			return size == 0;
		}
	}

	private int numberOfNodes() {
		int count = 0;
		for (int i = 0; i < givenInfix.length(); i++) {
			if (givenInfix.charAt(i) == '(' || givenInfix.charAt(i) == ')') {
				count++;
			}
		}
		return givenInfix.length() - count;
	}

	/*
	 * Return the original infix notation. You shouldn't just return the stored
	 * input string.
	 * recursive
	 */
	public String toString() {
		if (root == null)
			return "";
		return toStringHelper(root);
	}

	private String toStringHelper(Node root) {
		if (root == null)
			return "";
		if (root.left == null && root.right == null) {
			return root.val;
		}
		String operator = root.val;
		String left = toStringHelper(root.left);
		String right = toStringHelper(root.right);

		if (isOperator(root.left.val.charAt(0)) && priority(root.left.val.charAt(0)) < priority(operator.charAt(0))) {
			left = "(" + left + ")";
		}
		if (isOperator(root.right.val.charAt(0)) && priority(root.right.val.charAt(0)) < priority(operator.charAt(0))) {
			right = "(" + right + ")";
		}
		return left + operator + right;
	}

	/*
	 * Return the postfix version of the expression.
	 * recursive
	 */
	public String toPostfixString() {
		if (root == null)
			return "";
		StringBuilder sb = new StringBuilder();
		toPostfixHelper(root, sb);
		return sb.toString();
	}

	private void toPostfixHelper(Node root, StringBuilder sb) {
		if (root == null)
			return; // base case
		toPostfixHelper(root.left, sb); // recursive case
		toPostfixHelper(root.right, sb);
		sb.append(root.val);
	}

	public static void main(String[] args) {
		System.out.println("TEST 1");
		ParseTree p = new ParseTree();
		String s1 = "(2-4)*(6+9)"; // WORKS
		// String s1 = "2+4";
		p.buildTree(s1);
		System.out.println(p.eval());
		System.out.println(p.toString());
		System.out.println(p.toPostfixString());
		System.out.println(p.toPostFixIterative());
		System.out.println(p.iterativeEval());

		System.out.println("\nTEST 2");
		ParseTree p2 = new ParseTree();
		String s2 = "1*(2-4)/7"; // NOT WORKING
		p2.buildTree(s2);
		System.out.println(p2.eval());
		System.out.println(p2.toString());
		System.out.println(p2.toPostfixString());
		System.out.println(p2.iterativeEval());

		System.out.println("\nTEST 3");
		ParseTree p3 = new ParseTree();
		String s3 = "1+2*3";
		p3.buildTree(s3);
		System.out.println(p3.eval());
		System.out.println(p3.toString());
		System.out.println(p3.toPostfixString());
		System.out.println(p3.toPostFixIterative());
		System.out.println(p3.iterativeEval());

		System.out.println("\nTEST 4");
		ParseTree p4 = new ParseTree();
		String s4 = "(2+4+5)*6/6";
		p4.buildTree(s4);
		System.out.println(p4.toString());
		System.out.println(p4.eval());
		System.out.println(p4.iterativeEval());
		System.out.println(p4.toPostfixString());
		System.out.println(p4.toPostFixIterative());
	}
}
