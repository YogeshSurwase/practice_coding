package main.dsa;

/*
 * The Two Pointers Technique is a problem-solving strategy 
 * we use two variables (pointers) to traverse an array, string or linked list 
 * from different directions or at different speeds.
 * 
 * Its goal is to reduce time complexity by avoiding nested loops and
 * processing data in O(n) instead of O(n²).
 * 
 * 
 */
public class TwoPointerTechnique {
	
	// Program 1: Two Sum in Sorted Array (Using Opposite Direction)
	public static String findPairOfTagetSum(int[] arr, int target) {
		int left =0, right = arr.length-1;
		boolean found = false;
		String result = null;
		
		while(left < right) {
			int sum = arr[left] + arr[right];
			
			if(sum == target) {
				result = "Pair found at "+left +" and "+right+" index positions";
				found = true;
				break;
			}else if(sum < target) {
				left++;
			}else {
				right--;
			}
		}
		if(!found) {
			return "pair not found";
		}
		
		return result;
	}
	
	
	public static void main(String[] args) {
		int[] arr = {2, 3, 4, 7, 11, 15};
        int target = 10;
        
        System.out.println("two pointer technique");
        
        System.out.println("=> "+findPairOfTagetSum(arr, target));
		
	}

}
