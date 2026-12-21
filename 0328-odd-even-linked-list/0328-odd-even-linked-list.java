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
    public ListNode oddEvenList(ListNode head) {
         // Edge Case: If the list is empty or contains only one node, No rearrangement is required
         if(head==null || head.next==null){
            return head;
        }
        // Store the starting point of the even-positioned nodes
        ListNode evenHead=head.next;
        ListNode odd=head;  // Odd pointer starts at the first node (index 0)
        ListNode even=head.next; // Even pointer starts at the second node (index 1)
         // Continue until the even pointer or its next node becomes null
        while(even!=null && even.next!=null){      // 0 & 1 will give 0
           odd.next=even.next; // Connect the current odd node to the next odd-positioned node 
           odd=odd.next; // Move odd pointer forward

           even.next=odd.next; // Connect the current even node to the next even-positioned node
           even=even.next; // Move even pointer forward
        }
        // Connect the last odd-positioned node to the first even node
        odd.next=evenHead;
    return head; // Return the rearranged linked list
    }
}


/*
EXAMPLE 1: ODD NUMBER OF NODES

Input:  1 -> 2 -> 3 -> 4 -> 5
Output: 1 -> 3 -> 5 -> 2 -> 4

The even pointer eventually becomes null.
The while loop terminates because even == null.


EXAMPLE 2: EVEN NUMBER OF NODES

Input:  1 -> 2 -> 3 -> 4
Output: 1 -> 3 -> 2 -> 4

The even pointer reaches the last node (4).
Since even.next == null, the while loop terminates.


TIME COMPLEXITY: O(n)
We traverse the linked list once.

SPACE COMPLEXITY: O(1)
We use only three pointers: odd, even and evenHead.
*/