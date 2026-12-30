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
    // Two Pointers + Dummy Node Pattern
    public ListNode deleteMiddle(ListNode head) {
        ListNode dummy = new ListNode(0); // Create a dummy node pointing to head
        dummy.next=head;
        // Use slow and fast pointer to find middle of the linked list
        ListNode slow=dummy;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // Delete the middle node by skipping it
        slow.next=slow.next.next;
    return dummy.next; // Return the updated list, skipping the dummy node
    }
}
/*
Time Complexity: O(n)
Space Complexity: O(1)
*/