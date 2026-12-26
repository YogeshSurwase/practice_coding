package main.streamAPI;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

//Detect cycles in a list of parent-child relationships.
public class DetectCyclesInGraphLikeStructure {

	public static void main(String[] args) {
	
		List<Node> nodes = Arrays.asList(
				new Node(1,0),
				new Node(2,1),
				new Node(3,2),
				new Node(4,3),
				new Node(5,4),
				new Node(2,5));
				
//				new Node(1, 0), new Node(2, 1), new Node(3, 2), new Node(4, 3), new Node(5, 4), new Node(2, 5));
//
//		boolean hasCycle = nodes.stream()
//		    .anyMatch(node -> nodes.stream().filter(n -> n.id == node.parentId).anyMatch(n -> n.id == node.id));
//		System.out.println(hasCycle); // Output: true
		
		boolean hasCycle = nodes.stream()
			.anyMatch(node -> {
				Set<Integer> visited = new HashSet<>();
				Integer current = node.id;
				
				Map<Integer, Integer> parentMap = nodes.stream()
						.collect(Collectors.toMap(n -> n.id, n -> n.parentId, 
													(a,b) -> b));
				
				while(parentMap.containsKey(current)) {
					if(!visited.add(current)) {
						return true;
					}
					current = parentMap.get(current);
				}
				
				return false;
				
			});
		
		System.out.println(hasCycle);
	}
}
class Node{
	int id, parentId;
	
	Node(int id, int parentId){
		this.id = id;
		this.parentId = parentId;
	}
}
