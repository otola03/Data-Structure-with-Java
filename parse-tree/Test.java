public class Test {
    private static int getRoot(String exp, int l, int r) {
        int index = -1; // index of the lowest priority
        int indexPriority = -1;
        int paran = 0;
        int lastOperator = -1;
        for(int i = l; i < r + 1; i++) {
//            System.out.println("i: " + i + "\tindex: " + index + "\tindexPriority: " + indexPriority + "\tparan: " + paran);
            if(exp.charAt(i) == '(') ++paran;
            else if(exp.charAt(i) == ')') --paran;
            else if(isOperator(exp.charAt(i)) && paran == 0) {
                if(index < 0) {
                    index = i;
                    indexPriority = priority(exp.charAt(i));
                }
                else if(indexPriority >= priority(exp.charAt(i))) {
                    index = i;
                    indexPriority = priority(exp.charAt(i));
                }
            }
            else if(isOperator(exp.charAt(i))) lastOperator = i;
        }
        if(index < 0) {
            return lastOperator;
        }
        return index;
    }
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }
    private static int priority(char c) {
        if(c == '^') return 3;
        if(c == '*' || c == '/') return 2;
        if(c == '+' || c == '-') return 1;
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(getRoot("a*b+c", 0, 4));
        String s = "(a+b)*(c+d)";
        System.out.println(getRoot(s, 0,s.length() - 1));
        String s2 = "1*(2-4)/7";
        System.out.println(getRoot(s2, 0,s2.length() - 1));
        String s3 = "(1+5)";
        System.out.println(getRoot(s3, 0, s3.length() - 1));
        String s4 = "(1+5*2)";
        System.out.println(getRoot(s4, 0, s4.length() - 1));
        String s5 = "(a";
        System.out.println(getRoot(s5, 0, s5.length() - 1));
        String s6 = "b)";
        System.out.println(getRoot(s6, 0, s6.length()-1));
    }
}
