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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Merge Sort Pattern 
        // Create two pointers to traverse the input lists
        ListNode lst1 = list1;
        ListNode lst2 = list2;
        ListNode dummy = new ListNode(0); // Create a dummy node to simplify building the merged list
        ListNode current=dummy; // Current points to the last node in the merged list
        // Compare nodes while both lists have elements
        while(lst1!=null && lst2!=null){
            // If the first list has the smaller or equal value
            if(lst1.val<=lst2.val){
                current.next=lst1;  // Attach the first list's node to the merged list
                current=current.next; // Move current to the newly attached node
                lst1=lst1.next; // Move lst1 to its next node
            }
            else{
                current.next=lst2; // Attach the second list's node to the merged list
                current=current.next; // Move current to the newly attached node
                lst2=lst2.next; // Move lst2 to its next node
            }
        }
        // If list1 still has nodes, attach all remaining nodes
        if(lst1!=null){
            current.next=lst1;
        }
        // Otherwise, attach all remaining nodes from list2
        else if(lst2!=null){
            current.next=lst2;
        }
        
    return dummy.next; // Return the merged list, skipping the dummy node
        
    }
}

/*
Time Complexity: O(n + m)
- Each node from both lists is visited at most once.

Space Complexity: O(1)
- We reuse the existing nodes.
- Only a dummy node and a few pointers are used.
*/