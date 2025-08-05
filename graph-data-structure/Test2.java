import java.util.*;

public class Test2 {
    public static void main(String[] args) {
        Graph g = new Graph();
        g.addEdge(0, 1, 5);
        g.addEdge(6, 0, 8);
        g.addEdge(1, 2, 3);
        g.addEdge(3, 2, 7);
        g.addEdge(5, 4, 20);
        g.addEdge(0, 4, 2);
        g.addEdge(5, 6, 4);
        g.addEdge(2, 4, 16);
        
        System.out.println("nodes: " + g.nodeSet());
        System.out.println("Neighbors of 4: " + g.getNeighbors(4));

        System.out.println("number of nodes: " + g.numNodes());
        System.out.println("number of edges: " + g.numEdges());
        
        System.out.println("(4, 6): " + g.isEdge(6, 4)); // false
        System.out.println("(0, 1): " + g.isEdge(0, 1));
        System.out.println("(3, 2): " + g.isEdge(3, 2));
        System.out.println("(0, 6): " + g.isEdge(0, 6));
        System.out.println("(4, 0): " + g.isEdge(4, 0));
        System.out.println("(4, 2): " + g.isEdge(4, 2));
        System.out.println("(1, 2): " + g.isEdge(1, 2));
        System.out.println("(4, 5): " + g.isEdge(4, 5));
        System.out.println("(6, 5): " + g.isEdge(6, 5));

        System.out.println(g.getWeight(0, 4));
        System.out.println(g.getWeight(6, 0));
        g.setWeight(6, 0, 100);
        System.out.println(g.getWeight(0, 6));
        
        System.out.println(g.removeEdge(5, 2)); // false 
        System.out.println(g.removeEdge(5, 6));
        System.out.println("(6, 5): " + g.isEdge(6, 5)); // false
        System.out.println("number of nodes: " + g.numNodes());
        System.out.println("number of edges: " + g.numEdges());
        System.out.println(g.addEdge(5, 6, 4));

        System.out.println("\nBFS");

        Iterator<Integer> bfs = g.breadthFirstIterator(2);
        while(bfs.hasNext()) {
            Integer i = bfs.next();
            System.out.print(i + "  ");  // 2 1 3 4 0 5 6 
        }
        
        System.out.println("\n\nDFS");
        Iterator<Integer> dfs = g.depthFirstIterator(2);
        while(dfs.hasNext()) {
            System.out.print(dfs.next() + "  "); // 
        }

        System.out.println("\n");

        g.removeNode(1);
        System.out.println("(1, 0): " + g.isEdge(1, 0)); // all false
        System.out.println("(0, 1): " + g.isEdge(0, 1));
        System.out.println("(2, 1): " + g.isEdge(2, 1));
        System.out.println("(1, 2): " + g.isEdge(1, 2));
        System.out.println("\nNodes: " + g.nodeSet());
        System.out.println("Neighbors of 0: " + g.getNeighbors(0));
        System.out.println("number of nodes: " + g.numNodes());
        System.out.println("number of edges: " + g.numEdges());




    }
}
