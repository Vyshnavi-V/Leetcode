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
    public ListNode reverseList(ListNode head) {
        // Pointers Approach (prev,current,nxt)
        ListNode prev=null; // Initially, prev is null because the new tail must point to null
        ListNode current=head; // Start current pointer from the head
        // Traverse until current reaches null
        while(current!=null){
            ListNode nxt=current.next; // Store the next node before changing the link
            current.next=prev; // Reverse the link: point current to the previous node
            prev=current; // Move prev one step forward
            current=nxt; // Move current to the next node
        } 
    return prev;  // Prev becomes the new head of the reversed list
    }
}


/*
TIME COMPLEXITY: O(n)
- Each node is visited exactly once.

SPACE COMPLEXITY: O(1)
- Only three pointers are used (prev, current, nxt).

- eg:
    Input:  1 → 2 → 3 → null

    Initially: prev = null, current = 1

    After reversing all links:

    Output: 3 → 2 → 1 → null

    Key point:
    Store current.next in nxt before reversing the link,
    otherwise the remaining list will be lost.
*/