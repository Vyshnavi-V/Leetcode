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
        // Merge sort pattern
        ListNode current=head;  // Initialize current pointer at the head
        // Traverse while current and its next node are not null
        while(current!=null && current.next!=null){
            // Check whether the current node and next node have equal values
            if(current.val==current.next.val){
                // Skip the duplicate node by connecting current to the next-next node
                current.next=current.next.next; 
                
            }
            else{
                current=current.next; // Move current to the next node if values are different
            }
        }
    return head;  // Return the updated linked list
    }
}

/*
Time Complexity: O(n)
- Each node is visited at most once.

Space Complexity: O(1)
- Only one pointer is used.
- No additional data structure is required.
*/