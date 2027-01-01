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
    public ListNode partition(ListNode head, int x) {
        //Pattern: Two dummy nodes + pointer manipulation 

        ListNode dummy1 = new ListNode(0); // Create the first dummy node for the original list.
        dummy1.next=head;
        ListNode dummy2 = new ListNode(0);  // Create the second dummy node for nodes smaller than x.
        ListNode prev=dummy1; // prev tracks the node before temp in the original list.
        ListNode temp=head;  // temp traverses the original linked list.
        ListNode current=dummy2;  // current tracks the last node in the smaller list.
        // Traverse the entire linked list.
        while(temp!=null){
            // If the current node's value is smaller than x.
            if(temp.val<x){
                temp=temp.next;  // Move temp to the next node.
                current.next=prev.next; // Attach the node after prev to the smaller list.
                prev.next=temp; // Remove that node (smaller node) from its original position  by connecting prev to temp.
                current=current.next; // Move current to the newly attached node in smaller list(dummy2)
            }
             // If the value is greater than or equal to x, leave the node in the original list.
            else{
                temp=temp.next;
                prev=prev.next;
            }
        }
        current.next=dummy1.next; // Connect the smaller list to the remaining original list.
    return dummy2.next;   // Return the head of the partitioned list

    }
}

/*
Time Complexity: O(n)
- Each node is visited once.

Space Complexity: O(1)
- Only a constant number of pointers and two dummy nodes are used.
*/