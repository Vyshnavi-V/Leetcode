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
    public int pairSum(ListNode head) {
        // Slow & Fast Pointers + Reversal Pattern
        ListNode slow=head;
        ListNode fast=head.next;
        // Step 1: Find the middle of the linked list
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // Step 2: Reverse the second half of the linked list
        ListNode prev=null;
        ListNode current=slow.next;
        while(current!=null){
            ListNode nxt=current.next; // Store the next node
            current.next=prev; // Reverse the link
            prev=current; // Move prev forward
            current=nxt; // Move current forward
        }
        slow.next=prev; // Connect the first half to the reversed second half
        // Step 3: Calculate the maximum twin sum
        slow=head;
        int sum=0,max=0;
        while(prev!=null){
            sum=slow.val+prev.val;
            max=Math.max(max,sum); // Update maximum twin sum
            slow=slow.next;
            prev=prev.next;
        }
    return max; // Return the maximum twin sum
    }
}

/*
TIME COMPLEXITY: O(n)
- Find the middle: O(n)
- Reverse the second half: O(n)
- Calculate twin sums: O(n)

SPACE COMPLEXITY: O(1)
- Only a constant number of pointer variables are used.
*/