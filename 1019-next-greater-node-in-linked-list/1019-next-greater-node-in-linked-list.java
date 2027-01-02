/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        // Stack+Linked List Approach
        // STEP 1: Convert the linked list into an ArrayList.
        // This allows us to access elements using their indices.
        List<Integer> list = new ArrayList<>();
        ListNode current=head;
        while(current!=null){
            list.add(current.val);
            current=current.next;
        }
        // STEP 2: Create a stack to find the next greater element.
        Stack<Integer> stack = new Stack<>(); 
        int length=list.size();
        int[] arr = new int[length];  // Stores the next greater value for each node. By default, all elements are initialized to 0.
        // STEP 3: Traverse the array from right to left.
        for(int i=length-1;i>=0;i--){
            // Remove elements smaller than or equal to the current value. They cannot be the next greater element.
            while(!stack.isEmpty() && stack.peek()<=list.get(i)){
                stack.pop();
            }
            // If the stack is not empty, its top is the next greater value.
            if(!stack.isEmpty()){
                arr[i]=stack.peek();
            }
            // Push the current value as a candidate for the elements on its left.  
             stack.push(list.get(i));

        }
    return arr; // Return the array containing the next greater values.
    }
}

/*
Time Complexity: O(n)
- Each element is pushed once and popped at most once.

Space Complexity: O(n)
- ArrayList, stack and result array require linear space.
*/