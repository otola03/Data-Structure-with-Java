import java.util.*;

public class Test3 {
    public static void main(String[] args) {
        Graph g = new Graph();
        g.addEdge(2, 5, 0);
        g.addEdge(2, 7, 0);
        g.addEdge(2, 15, 0);
        g.addEdge(10, 15, 0);
        g.addEdge(10, 7, 0);
        g.addEdge(3, 7, 0);
        g.addEdge(1, 3, 0);

        g.removeEdge(7, 10);
        g.removeEdge(7, 2);

        System.out.println("\n\nDFS");
        Iterator<Integer> dfs = g.depthFirstIterator(10);
        while(dfs.hasNext()) {
            System.out.print(dfs.next() + "  "); // 
        }

        System.out.println("\n");

        g.addNode(2); // not added

        System.out.println(g.nodeSet());
    }
}