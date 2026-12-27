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
    public ListNode swapPairs(ListNode head) {
        // Pointer based approach with dummy node
        // If the list is empty, return null
        if(head==null){
            return null;
        }
        ListNode dummy = new ListNode(0); // Create a dummy node before the original head
        dummy.next=head;
        ListNode prev = dummy; // prev points to the node before the current pair
        // Continue swapping while two nodes are available
        while(prev.next!=null && prev.next.next!=null){
            // Identify the two nodes to be swapped
            ListNode first=prev.next;
            ListNode second=first.next;
            // Connect first node to the node after the pair
            first.next=second.next;
            second.next=first; // Point second node to first node
            prev.next=second; // Connect previous node to the second node 
            prev=first; // Move prev to the tail of the swapped pair
        }
    return dummy.next;  // Return the updated linked list
    }
}

/*
TIME COMPLEXITY: O(n)
- Each pair is visited and swapped once.

SPACE COMPLEXITY: O(1)
- Only a constant number of pointer variables are used.

Example:
    Input: 1 → 2 → 3 → 4

    Pair 1: Swap 1 and 2
            2 → 1 → 3 → 4

    Pair 2: Swap 3 and 4
            2 → 1 → 4 → 3

    Output: 2 → 1 → 4 → 3

    Note:
    Dummy node helps handle swapping the first pair.
    prev moves to the tail of each swapped pair.
*/