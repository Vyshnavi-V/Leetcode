/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        // Fast and Slow pointer approach
        // Initialize slow and fast pointers at the head
        ListNode slow=head;
        ListNode fast=head;
         // Continue until fast reaches the end of the list
        while(fast!=null && fast.next!=null){
            slow=slow.next; // Slow pointer moves one step
            fast=fast.next.next; // Fast pointer moves two steps
            if(slow==fast){ // If both pointers meet, a cycle exists
                return true;
            }
        }
    return false;   // If fast reaches null, the linked list has no cycle
    }
}

/*
TIME AND SPACE COMPLEXITY:

Time Complexity: O(n)
- In the worst case, the pointers traverse the linked list
  until they meet or fast reaches the end.

Auxiliary Space Complexity: O(1)
- Only two pointers are used: slow and fast.
*/