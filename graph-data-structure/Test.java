import java.util.*;

public class Test {
    public static void main(String[] args) {
        Connectable g = new Graph();

        g.addEdge(1, 2, 5);
        g.addNode(3);
        g.addEdge(2, 3, 1);
        g.addEdge(1, 4, 3);

        System.out.println(g.nodeSet()); // [1, 2, 3, 4]
        System.out.println(g.getNeighbors(1)); // [2, 4]

        /*
         * TESTING isEdge()
         */
        System.out.println(g.isEdge(4, 2)); // false
        System.out.println(g.isEdge(1, 3)); // false
        System.out.println(g.isEdge(1, 4)); // true
        System.out.println(g.isEdge(2, 1)); // true
        System.out.println(g.isEdge(3, 2)); // true
        
        System.out.println();

        /*
         * TESTING REMOVAL
         */
        System.out.println("Number of Edges before any removal: " + g.numEdges());
        System.out.println("Number of Nodes before any removal: " + g.numNodes());

        System.out.println(g.removeEdge(1, 4)); // true;
        System.out.println(g.removeEdge(5, 1)); // false
        System.out.println(g.isEdge(1, 4)); // false;
        System.out.println(g.numEdges()); // 2
        System.out.println(g.addEdge(4, 1, 3));

        System.out.println(g.removeNode(3));
        System.out.println(g.nodeSet()); // [1, 2, 4]
        System.out.println(g.isEdge(2, 3)); // false
        System.out.println(g.numEdges());  // 2

        /*
         * TESTING getWeight() & setWeight() METHODS
         */

         System.out.println(g.addEdge(2, 3, 1));

         System.out.println(g.getWeight(2, 1)); // 5
         System.out.println(g.getWeight(1, 2));
         System.out.println(g.getWeight(1, 4)); // 3
         System.out.println(g.getWeight(4, 1));
         System.out.println(g.getWeight(2, 3)); // 1
         System.out.println(g.getWeight(3, 2));

         System.out.println(g.getWeight(2, 4)); // error

         System.out.println(g.setWeight(3, 2, 100)); // true
         System.out.println(g.getWeight(3, 2)); // 100.0

         /*
          * TESTING BFS & DFS
          */

          Graph g2 = new Graph();
          g2.addEdge(1, 2, 5);
          g2.addEdge(1, 4, 3);
          g2.addEdge(3, 2, 1);
          System.out.println(g2.nodeSet()); // [1, 2, 3, 4]
          
          System.out.println("BFS");
          Iterator<Integer> bfs = g2.breadthFirstIterator(2);
          while(bfs.hasNext()) {
            Integer i = bfs.next();
            System.out.print(i + "  "); // 2 1 3 4
          }

          System.out.println();
          
          System.out.println("DFS");
          Iterator<Integer> dfs = g2.depthFirstIterator(2);
          while(dfs.hasNext()) {
            System.out.print(dfs.next() + "  "); // 2 1 4 3
          }

          System.out.println();


          Graph g3 = new Graph();
          g3.addEdge(2, 5, 0);
          g3.addEdge(2, 7, 0);
          g3.addEdge(2, 15, 0);
          g3.addEdge(10, 15, 0);
          g3.addEdge(10, 7, 0);
          g3.addEdge(3, 7, 0);
          g3.addEdge(1, 3, 0);

          System.out.println("BFS");
          Iterator<Integer> bfs2 = g3.breadthFirstIterator(2);
          while(bfs2.hasNext()) {
            Integer i = bfs2.next();
            System.out.print(i + "  "); 
          }

          System.out.println();

          System.out.println("DFS");
          Iterator<Integer> dfs2 = g3.depthFirstIterator(2);
          while(dfs2.hasNext()) {
            System.out.print(dfs2.next() + "  "); 
          }

          System.out.println();

          System.out.println(g3.nodeSet());
        
        }
}


// visited.add(src);
		// for(Edge e: h.get(src)) {
		// 	if(!visited.contains(e.target)) {
		// 		helper(e.target); // recursive
		// 	}
		// }
