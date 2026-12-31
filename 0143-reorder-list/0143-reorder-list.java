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
    public void reorderList(ListNode head) {
        // Reverse +  Merge Pattern
        // reverse 2nd half
        // divide the whole list in 2 halves
        // merge them back
        // Base case: If the list has only one node,
        if(head.next==null){
            return;
        }
        // STEP 1: Find the middle of the linked list using slow and fast pointers.
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // STEP 2: Divide the linked list into two halves.
        // Second half starts from the node after slow
        ListNode second=slow.next;
        slow.next=null;  // Disconnect the first half from the second half.
        ListNode first=head;  // First half starts from the original head.
        // STEP 3: Reverse the second half.
        ListNode prev=null;
        ListNode current=second;
        while(current!=null){
            ListNode nxt=current.next; // Store the next node before changing the link.
            current.next=prev; // Reverse the current node's link.
            // Move prev and current one step forward.
            prev=current;
            current=nxt;
        }
        second=prev; // Update second to point to the reversed second half.
        // STEP 4: Merge both halves alternately.
        ListNode lst1=first;
        ListNode lst2=second;
        ListNode mergeNode = new ListNode(0); // Create a dummy node to simplify merging.
        ListNode temp = mergeNode;
        while(lst1!=null && lst2!=null){
            temp.next=lst1; // Attach one node from the first half.
            temp=temp.next;
            lst1=lst1.next;
            temp.next=lst2; // Attach one node from the reversed second half.
            temp=temp.next;
            lst2=lst2.next;

        }
        // Attach any remaining nodes from the first half.
        if(lst1!=null){
            temp.next=lst1;
        }
        // Attach any remaining nodes from the second half.
        else if(lst2!=null){
            temp.next=lst2;
        }
    }
}

/*
Time Complexity: O(n)
- Finding the middle: O(n)
- Reversing the second half: O(n)
- Merging both halves: O(n)

Space Complexity: O(1)
- Only a constant number of pointers and one dummy node are used.
*/