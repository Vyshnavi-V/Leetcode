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
    public ListNode detectCycle(ListNode head) {
        // Fast and Slow Pointer Approach
        // Initialize slow and fast pointers at the head
        ListNode slow=head;
        ListNode fast=head;
        // 1. Detect whether a cycle exists
        while(fast!=null && fast.next!=null){
            slow=slow.next; // Slow pointer moves one step
            fast=fast.next.next; // Fast pointer moves two steps
            // If both pointers meet, a cycle exists
            if(fast==slow){
                // 2: Find the starting node of the cycle
                fast=head;   // Reset fast pointer to the head
                while(fast!=slow){
                    // Move both pointers one step at a time
                    slow=slow.next;
                    fast=fast.next;
                }
                // Both pointers meet at the starting node of the cycle
                return fast;
               
            }
        }
        
    return null; // If no cycle exists, return null
    }
}

/*
TIME AND SPACE COMPLEXITY:

Time Complexity: O(n)
- Phase 1: Detect the cycle using slow and fast pointers.
- Phase 2: Find the starting node of the cycle.
- Both phases take linear time.

Auxiliary Space Complexity: O(1)
- Only two pointers are used: slow and fast.
- No HashSet or additional data structure is required.
*/