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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Iterative Approach
        //  Calculate the length of the linked list
        int length=1;
        ListNode current=head;
        // Traverse until the last node and count the nodes
        while(current.next!=null){
            length++;
            current=current.next;
        }
        // If there is only one node, remove it
        if(head.next==null){
            head=null;
        return head;
        }
        // Edge Case: If n equals the length, remove the first node (head)
        if(length==n){
            head=head.next;
        return head;
        }
        //  Calculate the target position from the beginning
        int pos=length-n; // 5-2=3
        current=head; //Reset current to the first node
        for(int i=0;i<pos-1;i++){  // Move to the node just before the target node
            current=current.next;
        }
        // Skip the target node by connecting to the next node
        current.next=current.next.next;
    // Return the updated linked list   
    return head;
    }
}

/*
Time Complexity: O(n)
- One traversal to calculate the length.
- Another traversal to reach the target node.

Space Complexity: O(1)
- Only a few variables and pointers are used.
 */