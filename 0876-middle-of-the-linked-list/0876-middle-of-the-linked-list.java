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
    public ListNode middleNode(ListNode head) {
        // Fast and Slow Pointer Approach
        // Initialize both slow and fast pointers at the head
        ListNode slow=head;
        ListNode fast=head;

        // Continue until fast reaches the end of the linked list. 
        while(fast!=null && fast.next!=null){
            slow=slow.next; // Slow pointer moves one node at a time
            fast=fast.next.next; // Fast pointer moves two nodes at a time
        }
    return slow; // When fast reaches the end, slow will be at the middle node

    }
}

/*
TIME AND SPACE COMPLEXITY:

Time Complexity: O(n)
- Fast pointer moves two nodes at a time.
- The list is traversed only once.

Auxiliary Space Complexity: O(1)
- Only two pointers are used.
*/