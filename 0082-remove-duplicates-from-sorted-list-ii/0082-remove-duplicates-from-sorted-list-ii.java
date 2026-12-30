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
    public ListNode deleteDuplicates(ListNode head) {
        // Optimized Approach - Two Pointers + Dummy Node
        ListNode dummy = new ListNode(0); // Create a dummy node pointing to the head
        dummy.next=head;
        ListNode prev=dummy; // prev points to the last node that should remain in the result
        ListNode current=head; // current is used to traverse the linked list
        int val;
        // Traverse while current and its next node exist
        while(current!=null && current.next!=null){
            // Check whether two consecutive nodes have the same value
            if(current.val==current.next.val){
                val=current.val; // Store the duplicate value
                // Skip all nodes containing this duplicate value
                while(current!=null && val==current.val){ 
                    current=current.next;
                }
            }
           
            else{
                prev.next=current; // Current value is unique, so keep this node
                current=current.next; // Move current to the next node
                prev=prev.next; // Move prev to the last retained node
            }
        }  
        prev.next=current; // Connect the last retained node to the remaining node or null
    return dummy.next;  // Return the updated list, skipping the dummy node
    }
}
/*
Time Complexity: O(n)
- Each node is visited at most once.

Space Complexity: O(1)
- Only pointers and one integer variable are used.
- No extra data structure is required.
*/