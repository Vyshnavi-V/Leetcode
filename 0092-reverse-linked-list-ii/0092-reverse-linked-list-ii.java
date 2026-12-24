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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // Pointer Reversal Approach using Dummy Node (prev,current,nxt)
        // If left and right are equal, no reversal is needed
        if(left==right){
            return head;
        }
        // Create a dummy node before the original head
        ListNode dummy = new ListNode(0);
        // Initialize pointers at the dummy node
        dummy.next=head;
        ListNode l=dummy;
        ListNode r=dummy;
        ListNode temp=dummy;
        // Move temp to the node just before the left position
        for(int i=0;i<left-1;i++){
            temp=temp.next;
        }
        // Move l to the node at the left position
        for(int i=0;i<left;i++){
            l=l.next;
        }
        // Move r to the node at the right position
        for(int i=0;i<right;i++){
            r=r.next; 
        }
        // Start prev from the node after the right position
        ListNode prev=r.next;
        ListNode current=l;
        // Reverse the links between left and right positions
        while(prev!=r){
            ListNode nxt=current.next; // Store the next node
            current.next=prev; // Reverse the link
            prev=current;  // Move prev forward
            current=nxt;  // Move current forward
        }
        temp.next=prev; // Connect the reversed section to the remaining list
    return dummy.next; // Return the updated linked list
    }
}

/*
TIME COMPLEXITY: O(n)
- Traverse the list to reach the left and right positions.
- Reverse the selected portion.

SPACE COMPLEXITY: O(1)
- Only a constant number of pointer variables are used.
*/