import java.util.LinkedList;
import java.util.Stack;

enum OPER {
	PLUS, MINUS, TIMES, DIV, POW
};

/*
 *
 * push() method:
 * Use add() method in LinkedList to add the given object to the tail of the
 * list.
 *
 * Time Complexity Analysis: O(1)
 *
 * add() has O(1) time complexity.
 *
 *
 * pop() method:
 * Make a variable called "oldVal" and store the value of the last node in the
 * list.
 * Using removeLast() method in LinkedList, remove the last node.
 * Return oldVal.
 *
 * Time Complexity Analysis: O(1).
 *
 * removeLast() has O(1) time complexity.
 *
 *
 * peek() method:
 * Using getLast() method in LinkedList, return the value of the last element in
 * the list.
 *
 * Time Complexity Analysis: O(1).
 *
 * getLast() has O(1) time complexity.
 *
 *
 *
 * checkInfixSyntax() method:
 * This method checks if the given infix String is in a valid syntax.
 * Use a for loop that iterates from i = 0 to i = infix.length() - 2.
 * Each iteration, there are two variables, current and next.
 * "current" points at ith character of the given infix String, while "next"
 * points at (i + 1)th character.
 * If "current" is an operator, return false if "next" is also an operator or
 * closing parenthesis ).
 * If "current" is (, return false if next is an operator or ) or (.
 * If "current" is ), return false if next is not an operator.
 * If "current" is an operand, return false if "next" is also an operand.
 * Continue if next is closing parenthesis ).
 * Lastly, check if the last character is an operator or operand. If it's an
 * operator, return false.
 *
 * Time Complexity Analysis: O(N)
 *
 * Say infix.length() = N. Then, the loop runs about N - 1 times.
 * String.length() has constant time complexity.
 * Each iteration contains two variable assignments and if - else statements.
 * Variable assignments take constant time.
 * For if-else statements, isOperator() method is used. isOperator() has
 * constant time complexity. Inside if or else are also just simple statements
 * or comparisons.
 * Each iteration takes constant time. => The whole for loop takes O(N).
 * (Because it runs about N - 1 times).
 * The last line also uses isOperator(), charAt(), and length() methods, which
 * take constant time.
 * As a result, checkInfixSyntax() has O(N) time complexity.
 *
 *
 * isOperator() method:
 * This method checks if the given character is one of the operators: + - * / ^
 * Return true is the given character is operator. False otherwise.
 *
 * Time Complexity Analysis: O(1)
 *
 * This method simply compares the given character value, so it takes constant
 * time.
 * As a result, isOperator() has O(1) time complexity.
 *
 *
 * priority() method:
 * This method returns integers based on the given character.
 * When it is ^, return 3.
 * When it is * or /, return 2.
 * When it is + or -, return 1.
 * Otherwise, return -1 to indicate error.
 *
 * Time Complexity Analysis: O(1)
 *
 * This method simply returns integer values by comparing the given character
 * with different operators.
 * As a result, priority() has O(1) time complexity.
 *
 *
 * stackIsEmpty() method:
 * This method returns true if the stack is empty and false otherwise.
 * First, make a new variable called "temp" with StackLL<String> type instead of
 * Stackable<String> type.
 * "temp" reference is pointing at the same object as "stack" reference, which
 * means that they have the same content.
 * Since we type-casted, we can access LinkedList "ll" inside StackLL class.
 * Using isEmpty() method in LinkedList, return true if the list is empty and
 * false otherwise.
 *
 * Time Complexity Analysis: O(1)
 *
 * Making a variable "temp" takes constant time because this statement simply
 * assigns the reference of stack to temp.
 * isEmpty() method in LinkedList has O(1) time complexity.
 * As a result, stackIsEmpty() has O(1) time complexity.
 *
 *
 * size() method:
 * This method returns the size of the stack.
 * First, make a new variable called "temp" with StackLL<String> type instead of
 * Stackable<String> type.
 * "temp" reference is pointing at the same object as "stack" reference, which
 * means that they have the same content.
 * Since we type-casted, we can access LinkedList "ll" inside StackLL class.
 * Using size() method from LinkedList, return the size of the stack.
 *
 * Time Complexity Analysis: O(1)
 *
 * Making a variable "temp" takes constant time because this statement simply
 * assigns the reference of stack to temp.
 * size() method in LinkedList has O(1) time complexity.
 * As a result, size() has O(1) time complexity.
 *
 *
 * infix2Postfix() method:
 * First, check if the given infix String is empty. If it's empty, return empty
 * String.
 * Then, check is its syntax is correct. If not, throw an exception.
 *
 * Make a new StringBuilder object, "postfix".
 * Run a for loop that iterates from i = 0 to i = infix.length() - 1.
 * Inside the loop:
 * Make a char variable c, which is ith character of the given infix String.
 * If c is an operator: if the stack is empty or its priority is higher than the
 * top element in the stack, push it into the stack.
 * else, as long as the stack is not empty and its priority is lower than or
 * equal to the top element in the stack, pop the operators from the stack and
 * append them to postfix using append() method in StringBuilder class.
 * Then, push c into the stack so that we could use it later.
 * If c is an opening parenthesis: push it into the stack.
 * If c is a closing parenthesis: pop elements from the stack and append them to
 * "postfix" until the top element of the stack is opening parenthesis (.
 * After the while loop, pop the opening parenthesis ( from the stack.
 * If c is an operand: Append it to "postfix".
 *
 *
 * After the for loop, using a while loop, pop all the elements from the stack
 * and append them to "postfix".
 *
 * Lastly, return "postfix".
 *
 * Time Complexity Analysis: O(N^2)
 *
 * isEmpty() from String class has O(1) time complexity,
 * checkInfixSyntax() method has O(N) time complexity as explained above.
 * Making a new StringBuilder object takes constant time as it simply creates a
 * new instance of StringBuilder class.
 *
 * Say infix.length() = N.
 *
 * The for loop iterates about N times. ( i = 0 to i = N - 1)
 * .length() from String class has O(1) time complexity.
 * Each iteration (Inside the for loop):
 *
 * stackIsEmpty(), priority(), peek(), charAt(), valueOf(), pop(), push() has
 * O(1).
 * It is safe to say that append() from StringBuilder has O(1) time complexity
 * when appending just a single character.
 * equals() method from String class normally has O(N) time complexity where N
 * is the length of the input. However, in this implementation, the input size
 * is always 1.
 * Therefore, equals() method here will have O(1) time complexity.(The input is
 * always "(").
 *
 * For the while loops inside if-else statements, they will not iterate more
 * than N times because elements inside the stack cannot exceed N.
 * Each iteration of while loops contains append() and pop() methods, which take
 * constant time.
 * => The while loops have linear time complexity because each iteration takes
 * constant time but the loop iterates about N times (Although it is usually
 * less than N times).
 *
 * Because of the while loops, the for loop will have O(N^2) time complexity.
 *
 * The last while loop (the one outside the for loop) also takes linear time
 * because how many times it iterates is based on how many elements are left in
 * the stack.
 * toString method in StringBuilder class has O(N) time complexity where N is
 * the length of the StringBuilder object.
 * Because of the for loop, infix2postfix() method has O(N^2) time complexity.
 *
 * postfix2infix() method:
 *
 *
 */
public class Expression {

	Stackable<String> stack; // Don't change this

	public Expression() {
		stack = new StackLL<String>();
	}

	/*
	 * These methods return the converted infix/postfix.
	 * If there is a syntax error, return an empty string.
	 */
	public String infix2Postfix(String infix) {
		if (infix.isEmpty())
			return "";

		if (!checkInfixSyntax(infix)) {
			System.out.println("Syntax error in the given infix String");
			throw new IllegalArgumentException();
		}
		StringBuilder postfix = new StringBuilder();
		for (int i = 0; i < infix.length(); i++) {
			char c = infix.charAt(i);
			if (isOperator(c)) {
				if (stackIsEmpty() || priority(c) > priority(stack.peek().charAt(0))) {
					stack.push(String.valueOf(c));
				} else {
					while (!stackIsEmpty() && priority(c) <= priority(stack.peek().charAt(0))) {
						postfix.append(stack.pop());
					}
					stack.push(String.valueOf(c));
				}
			} else if (c == '(') {
				stack.push(String.valueOf(c));
			} else if (c == ')') {
				while (!stack.peek().equals("(")) {
					postfix.append(stack.pop());
				}
				stack.pop();
			} else {
				postfix.append(String.valueOf(c));
			}
		}
		while (!stackIsEmpty()) {
			postfix.append(stack.pop());
		}
		return postfix.toString();
	}

	public String postfix2Infix(String postfix) {
		if (postfix.isEmpty())
			return "";

		for (int i = 0; i < postfix.length(); i++) {
			char c = postfix.charAt(i);
			if (isOperator(c)) {
				if (this.size() <= 1) {
					System.out.println("Syntax error in the given postfix String");
					throw new IllegalArgumentException();
				}
				String s1 = stack.pop();
				String s2 = stack.pop();
				String combined = "(" + s2 + c + s1 + ")";
				stack.push(combined);
			} else {
				stack.push(String.valueOf(c));
			}
		}
		String result = stack.pop();
		if (this.size() > 0) {
			System.out.println("Syntax error in the given postfix String");
			throw new IllegalArgumentException();
		}
		return result;
	}

	public boolean isOperator(char c) {
		return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
	}

	public boolean checkInfixSyntax(String infix) {
		for (int i = 0; i < infix.length() - 1; i++) {
			char current = infix.charAt(i);
			char next = infix.charAt(i + 1);
			if (isOperator(current)) {
				if (isOperator(next))
					return false;
				if (next == ')')
					return false;
			} else if (current == '(') {
				if (isOperator(next))
					return false;
				if (next == ')' || next == '(')
					return false;
			} else if (current == ')') {
				if (!isOperator(next))
					return false;
			} else {
				if (next == ')')
					continue;
				if (!isOperator(next))
					return false;
			}
		}
		return !isOperator(infix.charAt(infix.length() - 1)); // 마지막에 operator 달려 있을 때 false
	}

	public int priority(char c) {
		if (c == '^') {
			return 3;
		}
		if (c == '*' || c == '/') {
			return 2;
		}
		if (c == '+' || c == '-') {
			return 1;
		}
		return -1;
	}

	public boolean stackIsEmpty() {
		StackLL<String> temp = (StackLL<String>) stack;
		return temp.ll.isEmpty();
	}

	public int size() {
		StackLL<String> temp = (StackLL<String>) stack;
		return temp.ll.size();
	}

	public static void main(String[] args) {
		// test codes
		Expression hw = new Expression();
		String infix = "a+b"; // "x-y+z/1-7*y" //"a-a-a-a-a*b*b*b*b"
		String postfix = "ab+";// "xy-z1/+7y*-" //"aa-a-a-ab*b*b*b*-"
		if (hw.infix2Postfix(infix).equals(postfix))
			System.out.println("Success");
		if (hw.postfix2Infix(postfix).equals(infix))
			System.out.println("Success");

		String badInfix = "a+-b"; // "a-a-a-a-a*b*b*b*b*"
		String badPostfix = "a+b"; // "a+b-c"
		if (hw.infix2Postfix(badInfix).equals(""))
			System.out.println("Success");
		if (hw.postfix2Infix(badPostfix).equals(""))
			System.out.println("Success");

	}
}

/*
 * Stackable interface.
 */
interface Stackable<E> {
	public E peek();

	public void push(E obj);

	public E pop();
}

class StackLL<E> implements Stackable<E> {
	LinkedList<E> ll = new LinkedList<>();

	public E peek() {
		return ll.getLast();
	}

	public void push(E obj) {
		ll.add(obj);
	}

	public E pop() {
		E oldVal = ll.getLast();
		ll.removeLast();
		return oldVal;
	}
}
