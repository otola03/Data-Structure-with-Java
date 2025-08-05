# Connectable Graph Interface and Implementation

This Java code defines an interface `Connectable` for a graph data structure and provides a concrete implementation using an adjacency list representation (`Graph` class). It also includes helper classes for edges and for performing Breadth-First Search (BFS) and Depth-First Search (DFS) traversals.

## `Connectable.java`

This file contains the core interface and the implementing classes.

### `Connectable` Interface

The `Connectable` interface defines the contract for a graph whose nodes are represented by `Integer` types. It outlines the fundamental operations that any class implementing it must provide.

**Methods:**

- `nodeSet()`: Returns a `Set<Integer>` of all nodes in the graph.
- `getNeighbors(int node)`: Returns a `Set<Integer>` of all nodes connected to the specified `node`.
- `breadthFirstIterator(int src)`: Returns an `Iterator<Integer>` that traverses the graph in a breadth-first manner starting from the `src` node.
- `depthFirstIterator(int src)`: Returns an `Iterator<Integer>` that traverses the graph in a depth-first manner starting from the `src` node.
- `addNode(int node)`: Adds a new node to the graph.
- `addEdge(int source, int target, double w)`: Adds a weighted, undirected edge between `source` and `target`. If the nodes do not exist, they are added automatically.
- `removeNode(int node)`: Removes a node and all its associated edges from the graph.
- `removeEdge(int source, int target)`: Removes the edge between `source` and `target`.
- `isEdge(int source, int target)`: Checks if an edge exists between two nodes.
- `getWeight(int source, int target)`: Returns the weight of the edge between two nodes.
- `setWeight(int source, int target, double w)`: Sets or updates the weight of an existing edge.
- `numNodes()`: Returns the total number of nodes in the graph.
- `numEdges()`: Returns the total number of edges in the graph.

### `Graph` Class

This class implements the `Connectable` interface using a `HashMap` where keys are the nodes (`Integer`) and values are a `LinkedList<Edge>` representing the adjacency list for each node.

- **Data Structure:** The choice of a `HashMap` for storing nodes allows for average O(1) time complexity for node lookups, additions, and removals. The `LinkedList<Edge>` stores the connections for each node.
- **Undirected Graph:** The implementation ensures that for every edge `(u, v)` added, the reverse edge `(v, u)` is also effectively created, maintaining the property of an undirected graph.

### Helper Classes

- **`Edge` Class:** A simple data structure to represent a weighted edge in the graph, containing the `source`, `target`, and `weight`.

- **`BFS` Class (implements `Iterator<Integer>`):**
  - Provides a breadth-first traversal of the graph.
  - It uses a `Queue` (implemented via a `LinkedList`) to keep track of nodes to visit next and a `HashSet` to store visited nodes to avoid cycles and redundant processing.

- **`DFS` Class (implements `Iterator<Integer>`):**
  - Provides a depth-first traversal of the graph.
  - It uses a `Stack` to manage the traversal order and a `HashSet` to keep track of visited nodes. The traversal logic is implemented in a `helper` method that populates a list in DFS order.

## Time and Space Complexity

The comments within the `Connectable.java` file provide a detailed, method-by-method analysis of the time and space complexity. Here is a summary:

| Method                 | Average Time Complexity | Worst-Case Time Complexity | Space Complexity (Average/Worst) | Notes                                                                 |
| ---------------------- | ----------------------- | -------------------------- | -------------------------------- | --------------------------------------------------------------------- |
| **`Graph` Operations** |                         |                            |                                  | `N` = number of nodes, `D` = degree of a node (neighbors)             |
| `addNode`              | O(1)                    | O(N)                       | O(1) / O(N)                      | Worst case occurs on HashMap rehash.                                  |
| `addEdge`              | O(D)                    | O(D)                       | O(1)                             | Dominated by `containsEdge` check.                                    |
| `removeNode`           | O(D^2)                  | O(D^2)                     | O(D)                             | Involves iterating through neighbors and calling `removeEdge` on each.|
| `removeEdge`           | O(D)                    | O(D)                       | O(1)                             | Requires finding the edge in two adjacency lists.                     |
| `getNeighbors`         | O(D)                    | O(D)                       | O(D)                             | Iterates through the adjacency list.                                  |
| `isEdge`               | O(D)                    | O(D)                       | O(1)                             | Checks the adjacency list of the source node.                         |
| `getWeight` / `setWeight`| O(D)                    | O(D)                       | O(1)                             | Requires finding the edge in the adjacency list.                      |
| `numNodes` / `numEdges`| O(1)                    | O(1)                       | O(1)                             | Stored as variables.                                                  |
| **Iterators**          |                         |                            |                                  | `V` = Vertices (Nodes), `E` = Edges                                   |
| `breadthFirstIterator` | O(V + E)                | O(V + E)                   | O(V)                             | Standard BFS complexity.                                              |
| `depthFirstIterator`   | O(V + E)                | O(V + E)                   | O(V)                             | Standard DFS complexity.                                              |

## How to Use

```java
// In your main method or a test file

// 1. Create a new graph instance
Connectable myGraph = new Graph();

// 2. Add nodes and edges
myGraph.addNode(1);
myGraph.addNode(2);
myGraph.addEdge(1, 2, 5.0); // Add an edge between node 1 and 2 with weight 5.0
myGraph.addEdge(2, 3, 2.5); // Node 3 is created automatically

// 3. Check graph properties
System.out.println("Number of nodes: " + myGraph.numNodes()); // Output: 3
System.out.println("Number of edges: " + myGraph.numEdges()); // Output: 2
System.out.println("Is there an edge between 1 and 3? " + myGraph.isEdge(1, 3)); // Output: false

// 4. Traverse the graph using an iterator
System.out.println("BFS traversal starting from node 2:");
Iterator<Integer> bfs = myGraph.breadthFirstIterator(2);
while (bfs.hasNext()) {
    System.out.print(bfs.next() + " "); // Output: 2 1 3
}

System.out.println("
DFS traversal starting from node 2:");
Iterator<Integer> dfs = myGraph.depthFirstIterator(2);
while (dfs.hasNext()) {
    System.out.print(dfs.next() + " "); // Output: 2 3 1 (or another valid DFS order)
}
```
