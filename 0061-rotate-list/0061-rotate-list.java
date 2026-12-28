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
    public ListNode rotateRight(ListNode head, int k) {
        // Pointer based pattern
        // Return the list as it is if empty, has one node, or k = 0
        if(head==null || head.next==null || k==0){
            return head;
        }
        ListNode current=head;
        int length=1;
        // Calculate the length and move current to the last node
        while(current.next!=null){
            length++;
            current=current.next;
        }
        k=k%length; // Reduce k to avoid unnecessary rotations
        // If k is 0, no rotation is required
        if(k==0){
            return head;
        }
        current.next=head; // Connect the last node to the head to form a circular list
        // Find the new tail by moving k steps from the original head
        ListNode newHead = head; 
        int steps=length-k; // Calculate the position of the new tail (length - k)
        // Move newHead to the node just before the new head
        for(int i=1;i<steps;i++){
            newHead=newHead.next;
        }
        head=newHead.next; // The node after the new tail becomes the new head
        newHead.next=null; // Break the circular link to form the rotated list
    return head; // Return the new head

    }
}

/*
TIME COMPLEXITY: O(n)
- Find the length and last node: O(n)
- Move to the new tail: O(k), where k < n

SPACE COMPLEXITY: O(1)
- Only a constant number of pointer variables are used.
*/