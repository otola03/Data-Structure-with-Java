import java.util.Iterator;
import java.util.Set;
import java.util.*;

/*
 * We will use an Integer type to represent each node.
 */
public interface Connectable {
	public Set<Integer> nodeSet(); // return the set of nodes
	public Set<Integer> getNeighbors(int node); // return the set of neighbors connected to 'node'
	
	public Iterator<Integer> breadthFirstIterator(int src); // return the iterator on nodes in a breadth-first manner
	public Iterator<Integer> depthFirstIterator(int src); // same as above in a depth-first manner
	
	public void addNode(int node); // add a new vertex into the current graph.
	public boolean addEdge(int source, int target, double w); // add a new edge. also add non-existing nodes. return false if edge already exists. 
	public boolean removeNode(int node); // remove node. return false if node doesn't exist.
	public boolean removeEdge(int source, int target); // remove edge. return false if edge doesn't exist.
	public boolean isEdge(int source, int target); // Returns true if source-target is a valid edge. The source-target order doesn't matter in undirected graphs.
	
	public double getWeight(int source, int target); // return weight of edge (what if edge doesn't exist?).
	public boolean setWeight(int source, int target, double w); // set the weight. existing weights are overwritten. if edge doesn't exist, return false;
	public int numNodes(); // return the total number of nodes. should have O(1) time complexity.
	public int numEdges(); // return the total number of edges. should have O(1) time complexity.
}

/*
 * <Graph> 
 * 
 * Constructor: The constructor simply instantiates "nodes" and set numEdges to 0. "nodes" is a HashMap structure where Keys are the nodes and Values are the Edges with source node of that corresponding Key. 
 * 				Instantiating new HashMap and just assigning numEdges to 0 takes O(1) time complexity and space complexity.
 * 
 * nodeSet(): This method returns the Set of nodes of the graph. This can be done by returning keySet() from "nodes" because Keys in "nodes" represent each node. 
 * 			  This operation takes O(1) time and space complexity. 
 * 
 * getNeighbors(): First, check if the given node is valid by checking if "nodes" has such Key. If not, return null. Otherwise, make new HashSet with Integer type called "res" and LinkedList "list" which points at 
 * 				the value of "nodes". "res" will store the given node's neighbors. Iterate through the list. Each edge's target node will be its neighbor, so add target nodes to "res". Lastly, return "res".
 * 				Assuming HashMap has a uniform hashing function, containsKey() from HashMap takes O(1) time complexity. Similarly, get() takes constant time as well.  Making new HashSet and list takes constant time and space complexity. 
 * 				However, we have to iterate through all the edges with the source node being the given node. Say the size of the "list" is N. Then, the for loop will iterate about N times. Each iteration, add() from HashSet is used, which 
 * 				takes amortized constant time because resizing of the underlying table might happen. This means that it will take O(1) on avereage but O(N) in the worst case where N is the number of elements in HashSet. 
 * 				When resizing happens, the space complexity of add() from HashSet is linear in the number of elements, but O(1) on average. 
 * 				Therefore, the overall time complexity will be O(N) on average but O(N^2) in the worst case. The space complexity would be O(1) on average but O(N) in the worst case. 
 * 
 * addNode(): First, check if the given node already exists in the graph. If it does, just return immediately. After checking, use put() from HashMap to add new Node. The value will be an empty list with Edge type.
 * 			  containsKey() from HashMap takes O(1) time complexity. put() takes O(1) on average, but when rehashing happens, it may take O(N) where N is the number of elements in HashMap 
 * 			  because we have to redistribute each element in the HashMap. When rehashing, space complexity is O(N) but O(1) on average when there's no rehashing. Instantiating new LinkedList takes O(1) for both time and space complexity. 
 * 			  Thus, the overall time complexity is O(1) on average but O(N) in the worst case and space complexity is O(1) on average but O(N) in the worst case. 
 * 
 * addEdge(): First, if nodes already has both source and target and the edge already exists, return false. If source node does not exist, add source node. If target node doesn't exist, add target node. 
 * 			  Create newEdge with source being the source node and target being the target node. Then add newEdge to the List e1 whose key is source. Since this is undirected graph, we have to add edge whose source 
 * 			  node is target and target node is source. The process is the same. Lastly, increment numEdges by 1 and return true. 
 * 			  containsKey() and get() from HashMap takes O(1) time complexity. containsEdge() takes O(N) time complexity where N is the length of the list corresponding to that key. 
 * 			  As explained above, put() from HashMap takes O(1) on average but O(N) in the worst case when rehashing takes place for both time and space. get() from HashMap takes constant time. 
 * 			  Since values of HashMap "nodes" are implemented using LinkedList, add() takes O(1) time and space complexity. Instantiating new LinkedLists and making new Edge variables all take constant time and space complexity.
 * 			  Thus, the overall time and space complexity is O(1) on average but O(N) in the worst case.
 * 
 * containsEdge(): This method receives source node and target node, and looks for the edge with that property. First, make "edges" which points at value corresponding to "source" key in "nodes". 
 * 					Iterate through "edges". Say each Edge in the List is e. If both source and target node of e is the same as the given two variables, return true. If not, return false. get() from HashMap takes O(1) time.
 * 					Say the length of "edges" is N. Then, we have to go through each element of "edges" and simply check source and target nodes, so the overall time complexity is O(N). Making "edges" takes O(1) space complexity 
 * 					because we're not creating any kind of array or something that is based on the input variable. 
 * 					Thus, the overall time complexity is O(N) and space complexity is O(1).
 * 
 * removeNode(): If the given node does not exist in "nodes", return false. Make a new ArrayList called "neighbors". Make a LinkedList variable "list" which points at the value corresponding to "node" key in "nodes". 
 *  			Using for loop, add node's neighbors to "neighbors". Next, remove edges whose source node is node's neighbor and target node is the given node. Lastly, remove the whole "node" key from "nodes" and return true. 
 * 				containsKey() and get() from HashMap takes constant time. Making new ArrayList variable and "list" that points at another linkedlist takes constant time and space complexity. Say the size of "list" is N. Then, the for loop iterates about 
 * 				N times, and in each iteration, each edge's target node is added to "neighbors". add() from ArrayList takes amortized constant time, so O(1) time complexity on average and O(N) in the worst case where resizing the underlying 
 * 				array happens. It also has amortized space complexity. As a result, the first for loop takes O(N) time complexity on average but O(N^2) in the worst case. It also has O(1) space complexity on average but O(N) in the worst case. 
 *              (Note that resizing the underlying array rarely happens). Say the size of "neighbors" is N. size() from ArrayList takes O(1) time complexity. 
 * 				Then, the second for loop iterates about N times. Each iteration, we call removeEdge() function, which takes O(N^2) time. get() from ArrayList
 * 				takes constant time because ArrayList supports random access feature. removeEdge() takes O(1) space. Thus, the second loop takes O(N^3) time complexity and O(1) space complexity.
 * 				Finally, removing Key from HashMap takes O(1) time complexity. 
 * 				Thus, the overall time complexity is O(N^3) and O(1) space complexity on average but O(N) space complexity in the worst case. (amortized)
 * 
 * removeEdge(): First, check if the given edge information is valid using isEdge(), and return false if not valid. First, consider the case where "source" is a source node. Make a LinkedList variable "list1" that points at 
 *  			the value corresponding to "source" key. Using for loop, iterate through list1. Each iteration, say e is ith Edge in list1. If both source and target information of e match the given variables, remove e and break the loop. 
 * 				Consider the case where "target" is a source node. The process is exactly the same as the previous case, except that after removing the edge, we decrement numEdges by 1 and return true. If removal failed, return false. 
 * 				isEdge() takes O(N) time complexity and O(1) space. get() from HashMap and size() from LinkedList takes constant time. Say the size of list1 is N. 
 * 				Then, the first for loop iterates about N times. Each iteration, get() from LinkedList takes linear time complexity, but remove() takes constant time. 
 * 				Thus, the first for loop takes O(N^2) time complexity but O(1) space complexity because only one simple Edge variable "e" is made. 
 * 				This is also the case for the second for loop because the process is exactly the same.  
 * 				Thus, the overall time complexity is O(N^2) and space complexity is O(1).
 * 
 * isEdge(): If either source or target node does not exist as Key, return false. Make a boolean varaible called "found" and set it to false. First, consider the case where the edge has "source" as a source node and "target" as a target node.
 * 			Make a LinkedList variable "e1" that points at the value corresponding to "source". Iterate through e1 and if the edge has "source" as a source node and "target" as a target node, set found to true. 
 * 			Next, consider the case where the edge has "source" as a target node and "target" as a source node. The process is exactly the same as the previous case. Lastly, return "found". 
 * 			containsKey() and get() from HashMap takes constant time. Making "found" variable simply takes O(1) space complexity. get() from HashMap takes constant time. Say e1's size is N. Then, the first for loop iterates about N times, checking source and target values. 
 * 			Each iteration takes O(1), so the first for loop takes O(N) time complexity. This is also the case for the second loop. 
 * 			Thus, the overall time complexity is O(N) and space complexity is O(1). 
 * 
 * getWeight(): Use try - catch structure because the given Edge information may be invalid. First, check if the edge is valid using isEdge(). If invalid, throw exception. 
 * 				Make a LinkedList variable called "list" that points at the value corresponding to "source" key. Iterate through list. Each iteration, check whether source and target node match. If there is a match, return that edge's weight.
 * 			    If error is caught, print out the error message and return -1. isEdge() takes O(N) time and O(1) space complexity. Say "list" has the size of N. Since the for loop iterates through list, the loop takes O(N) time complexity. 
 * 				Note that each iteration simply compares two integer values and makes no additional variable, and therefore time and space complexity is O(1) for each iteration. 
 * 				Thus, the overall time complexity is O(N) and space complexity is O(1).
 * 
 * setWeight(): If the given edge information is invalid, return false. Make a new Edge variable called "tEdge", which means target Edge. Make "list" which points at the value corresponding to "source" key. 
 * 				Run a for loop that iterates through list. Say the Edge of each iteration is e. Each iteration, look for the target Edge. If there is a match, set tEdge to e, then break out of the loop.
 * 				If tEdge is not null, it means we found the relevant edge, so set tEdge's weight to the given "w". Repeat this process but this time "target" is a source node of the edge. If successful, return true. Else, return false.
 * 				isEdge() takes O(N) time and O(1) space complexity. Making tEdge and list both take O(1) space and time complexity. get() from HashMap takes constant time. Say the size of list is N. 
 * 				Then, the for loop runs about N times, with each iteration taking constant time. This is because in each iteration, there are only simple integer comparisons and update of tEdge. 
 * 				Updating tEdge's weight information takes constant time. This is also the case for the second for loop and the update of tEdge2.
 * 				Thus, the overall time complexity is O(N) and space complexity is O(1). 
 * 
 * breadthFirstIterator(): If the given starting node does not exist, return null. 
 * 							Make a new Iterator variable "b" with Integer type. Instantiate b with BFS class. Lastly, return b.
 * 							Because the constructor for BFS takes constant time and space complexity, this method takes O(1) time and space complexity.
 * 
 * BFS Class: This class implements Iterator interface. It has three global variables. "h" is HashMap that represents the whole graph structure, just like "nodes" from Graph class. LinkedList "list" will be used to 
 * 				store nodes. HashSet "visited" is made to mark the visited nodes. The constructor receives h and the starting node "src". Update h, instantiate "visited", and add src to the list.
 * 				Instantiating HashSet takes constant time and space complexity. add() in LinkedList takes O(1) time and space complexity. 
 * 				Thus, the constructor takes constant time and space complexity. 
 * 
 * 			hashNext(): if "list" is Empty, return false. Return true otherwise. This is because empty list means that there are no more nodes to be visited. 
 * 						This takes O(1) time and space.
 * 			
 * 			next(): remove the first element from list and call it "node". Using for loop, iterate node's edges. Say each edge is e. Then, node's neighbors are target nodes of e. 
 * 					If a neighbor is not visited and list does not contain it, add it to list. Lastly, mark node as visited by adding it to "visited". Finally, return node. 
 * 					remove() from LinkedList takes O(1) time. Making an int variable takes O(1) space. get() from HashMap takes O(1) time. Say the list (value from h) corresponding to node (key from h) has the size of N. 
 * 					Then, the for loop iterates about N times. Each iteration, contains() and add() are used. contains() from HashSet takes constant time. contains() from LinkedList takes linear time because we have to traverse through 
 * 					all of the elements. add() from LinkedList takes O(1) time and space. Thus, the whole loop takes O(N^2) time and O(1) space. add() from HashSet takes O(1) on average but takes O(N) when rehashing and redistributing all 
 * 					the elements takes place. 
 * 					Thus, the overall time complexity is O(N^2) for time and O(1) for space.
 * 
 * depthFirstIterator(): If the given starting node does not exist, return null. 
 * 							Make a new Iterator variable "d" with Integer type. Instantiate d with DFS class. Lastly, return d.
 * 							Because the constructor for DFS takes O(N^2) time on average, O(N^3) time in the worst case, and O(1) space complexity, this method follows them as well. 
 * 
 * DFS Class: This class implements Iterator interface. It has four global variables. "h" is a HashMap, which is the same as the one in BFS. "list" will be used to store elements in DFS order. "visited" is made to mark visited nodes.
 * 			  "src" is the starting node given in the constructor. The constructor receives h and "src". Update h, instantiate "visited", set "src", then call helper() by passing src in. helper() will build "list" and store elements in DFS order. 
 * 			
 * 				helper(): receives starting node, src. Create a Stack called "helper".  "helper" is used to see nodes to be visited in the future. First, push src into the stack. Make an int variable called "curr" which keeps track of 
 * 							current node. Run a while loop that iterates as long as "helper" isn't empty. Pop from the stack and set it to curr. If curr is not visited yet, add it to "visited" and to list. Then, 
 * 							using for loop, add curr's neighbors to stack. if they're not visited yet. Adding to stack means that they will be visited in the future. 
 * 							push() from stack takes amortized constant time and pop() takes O(1) time. isEmpty() for stack takes constant time, contains() from HashSet takes constant time, add() for LinkedList takes constant time. 
 * 							As mention above, add() for HashSet takes amortized constant time. (Linear time when rehashing takes place). get() from HashMap takes constant time as well. Instantiating Stack takes both constant space and time. 
 * 							Because "helper" represents nodes to be visited, the while loop will run about N times where N is the number of nodes. The for loop inside will run about N times where N is the number of neighbors of curr. 
 * 							The for loop then takes O(N) on average  but quadratic in the worst case because push() from stack takes amortized constant time. 
 * 							Thus, the whole while loop will take O(N^2) time  on average but O(N^3) in the worst case. It will have space complexity of O(1). 
 * 
 * 				next(): remove() from LinkedList takes O(1) time and space complexity.
 * 				hasNext(): isEmpty() from LinkedList takes O(1) time and space.
 * 		
 * numNodes(): Simply return the number of Keys in nodes using size() from HashMap. This takes O(1) time and space complexity.
 * 
 * numEdges(): Simply return the number of Edges using numEdges variable. This takes O(1) time and space complexity. 
 * 				
 */

class Graph implements Connectable {

	HashMap<Integer, LinkedList<Edge>> nodes;
	private int numEdges;

	public Graph() {
		nodes = new HashMap<>();
		this.numEdges = 0;
	}

	public Set<Integer> nodeSet() {
		return nodes.keySet();
	}

	public Set<Integer> getNeighbors(int node) {
		if(!nodes.containsKey(node)) return null; // no such node

		HashSet<Integer> res = new HashSet<>();
		LinkedList<Edge> list = nodes.get(node);

		for(Edge e: list) {
			res.add(e.target);  // add targets to the Set 
		}

		return res;
	}

	public void addNode(int node) {
		if(nodes.containsKey(node)) return; // already exists (NO DUPLICATE?)
		nodes.put(node, new LinkedList<Edge>());
	}

	public boolean addEdge(int source, int target, double w) {
		if(nodes.containsKey(source) && nodes.containsKey(target) && containsEdge(source, target)) {
			return false;
		}
		// add non-existing nodes
		if(!nodes.containsKey(source)) {              
			nodes.put(source, new LinkedList<Edge>()); // no source node
		} 
		if(!nodes.containsKey(target)) {
			nodes.put(target, new LinkedList<Edge>()); // no target node
		}
		Edge newEdge = new Edge(source, target, w); // when source is src
		LinkedList<Edge> e1 = nodes.get(source);
		e1.add(newEdge);

		Edge newEdge2 = new Edge(target, source, w); // when target is src
		LinkedList<Edge> e2 = nodes.get(target);          // need to add for target as well because undirected
		e2.add(newEdge2);

		numEdges++;
		return true;
	}
	private boolean containsEdge(int source, int target) {
		LinkedList<Edge> edges = nodes.get(source);
		for(Edge e: edges) {
			if(e.source == source && e.target == target) {
				return true;
			}
		}
		return false;
	}
    // MAKE SURE TO CHANGE NUMEDGES
	public boolean removeNode(int node) { 
		if(!nodes.containsKey(node)) return false; // no such node

		List<Integer> neighbors = new ArrayList<>();
		LinkedList<Edge> list = nodes.get(node);
		for(Edge e: list) {
			neighbors.add(e.target);
		}

		for(int i = 0; i < neighbors.size(); i++) {
			removeEdge(neighbors.get(i), node); // when neighbors are src and node is tgt
		}

		nodes.remove(node); // when node is src, just remove whole list corresponding to that node

		return true;
	}

	public boolean removeEdge(int source, int target) {
		if(!isEdge(source, target)) return false; // when invalid edge, return false

		LinkedList<Edge> list1 = nodes.get(source); // when source is src
		for(int i = 0; i < list1.size(); i++) {
			Edge e = list1.get(i);
			if(e.source == source && e.target == target) {
				list1.remove(i);
				break;
			}
		}

		LinkedList<Edge> list2 = nodes.get(target); // when target is src
		for(int i = 0; i < list2.size(); i++) {
			Edge e = list2.get(i);
			if(e.source == target && e.target == source) {
				list2.remove(i);
				numEdges--;
				return true;
			}
		}
		return false;
	}

	public boolean isEdge(int source, int target) {
		if(!nodes.containsKey(source) || !nodes.containsKey(target)) { // doesn't have such node
			return false;
		}

		boolean found = false;

		LinkedList<Edge> e1 = nodes.get(source);  // when source is src
		for(Edge e: e1) {
			if(e.source == source && e.target == target) {
				found = true;
			}
		}
		// undirected, so need to check both sides just in case
		LinkedList<Edge> e2 = nodes.get(target);  // when target is src
		for(Edge e: e2) {
			if(e.source == target && e.target == source) {
				found = true;
			}
		}
		return found;
	}

	public double getWeight(int source, int target) {
		try {
			if(!isEdge(source, target)) throw new Exception(); // if edge doesn't exist, throw exception

			LinkedList<Edge> list = nodes.get(source);
			for(Edge e: list) {                              // find target Edge
				if(e.source == source && e.target == target) {
					return e.weight;
				}
			}
			return -1;
		} catch(Exception e) {
			System.out.println("Edge does not exist.");
			return -1;
		}
	}

	public boolean setWeight(int source, int target, double w) {
		if(!isEdge(source, target)) return false;  // edge doesn't exist

		Edge tEdge = null;
		LinkedList<Edge> list = nodes.get(source);
		for(Edge e: list) {                             // find target Edge
			if(e.source == source && e.target == target) {
				tEdge = e;
				break;
			}
		}
		if(tEdge != null) {
			tEdge.weight = w;
		}

		Edge tEdge2 = null;
		LinkedList<Edge> list2 = nodes.get(target);
		for(Edge e: list2) {
			if(e.source == target && e.target == source) {
				tEdge2 = e;
				break;
			}
		}
		if(tEdge2 != null) {
			tEdge2.weight = w;
			return true;
		}
		return false;
	}

	public Iterator<Integer> breadthFirstIterator(int src) {
		if(!nodes.containsKey(src)) return null; // node src does not exist
		Iterator<Integer> b = new BFS(nodes, src);
		return b;
	}

	public Iterator<Integer> depthFirstIterator(int src) {
		if(!nodes.containsKey(src)) return null; // node src does not exist
		Iterator<Integer> d = new DFS(nodes, src);
		return d;
	}


	public int numNodes() {return nodes.size();}
	public int numEdges() {return this.numEdges;};
}

class Edge {
	double weight;
	int source, target;

	public Edge(int src, int tgt, double weight) { // undirected
		this.weight = weight;
		this.source = src;
		this.target = tgt;
	}
}

class BFS implements Iterator<Integer> {
	HashMap<Integer, LinkedList<Edge>> h;
	LinkedList<Integer> list = new LinkedList<>();
	HashSet<Integer> visited;

	public BFS(HashMap<Integer, LinkedList<Edge>> h, int src) {
		this.h = h;
		visited = new HashSet<>();
		list.add(src);
	}

	public boolean hasNext() {
		return !list.isEmpty();
	}

	public Integer next() {
		int node = list.remove();
		for(Edge e: h.get(node)) {
			if(!visited.contains(e.target) && !list.contains(e.target)) { // only add to list if that neighbor is not visited yet
				list.add(e.target);
			}
		}
		visited.add(node); // mark visited node
		return node;
	}
}

class DFS implements Iterator<Integer> {
	HashMap<Integer, LinkedList<Edge>> h;
	LinkedList<Integer> list = new LinkedList<>();
	HashSet<Integer> visited;
	int src;

	public DFS(HashMap<Integer, LinkedList<Edge>> h, int src) {
		this.h = h;
		visited = new HashSet<>();
		this.src = src;
		helper(src);
		// System.out.println("LIST CONTENT: " + list); // [2, 1, 4, 3]
	}

	public boolean hasNext() {
		return !list.isEmpty();
	}

	public Integer next() {
		return list.remove();
	}

	/*
	 * make list
	 * => list in dfs order when done
	 */
	private void helper(int src) { 
		Stack<Integer> helper = new Stack<>();
		helper.push(src);
		int curr;
		while(!helper.isEmpty()) {
			curr = helper.pop();
			if(!visited.contains(curr)) {
				visited.add(curr);
				list.add(curr);
			}
			for(Edge e: h.get(curr)) {
				int target = e.target;
				if(!visited.contains(target)) {
					helper.push(target);
				}
			}
		}
	}
}



