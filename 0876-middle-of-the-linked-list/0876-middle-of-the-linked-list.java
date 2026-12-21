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
    public ListNode middleNode(ListNode head) {
        // Brute Force Approach
        // Initialize a pointer at the head
        ListNode a=head;
        // Variable to calculate the length of the linked list
        int len=0;
         // Traverse the linked list and calculate its length
        while(a!=null){
            len++;
            a=a.next;
        }
        // Calculate the middle index
        int mid=len/2;
        a=head; // Reset pointer to the head
         // Move the pointer to the middle index
        for(int i=0;i<mid;i++){
            a=a.next;
        }
    return a; // Return the middle node
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. Calculate the length:
   Time Complexity: O(n)

2. Calculate the middle index:
   Time Complexity: O(1)

3. Traverse to the middle node:
   Time Complexity: O(n)

Overall Time Complexity: O(n)
Auxiliary Space Complexity: O(1)

n = Number of nodes in the linked list.
*/