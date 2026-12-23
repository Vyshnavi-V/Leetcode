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
        // Create a dummy node with value 0 before the original head
        // 0->1->2->3->4->5->null || 0->1->null (To deal with cases where there is only one node and n=1 )
       ListNode dummyNode=new ListNode(0); 
       // Make dummy Node the head
       dummyNode.next=head;
       head=dummyNode;
       // Start both pointers from the dummy node
       ListNode slow=head;
       ListNode fast=head;
       // Move fast pointer n+1 steps ahead. This maintains a gap of n nodes between slow and fast
       for(int i=0;i<=n;i++){
        fast=fast.next;
       }
       // Move both pointers one step at a time. When fast reaches null, slow will be just before the target node
       while(fast!=null){
        slow=slow.next;
        fast=fast.next;
       }
       slow.next=slow.next.next; // Skip the target node to remove it from the linked list
    return dummyNode.next; // Return the updated list (dummyNode.next is the actual head)
       
    }
}

/*
TIME COMPLEXITY:
O(n) - We traverse the linked list using the fast and slow pointers.

SPACE COMPLEXITY:
O(1) - We use only a constant number of pointer variables.
*/