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
    public ListNode sortList(ListNode head) {
        // Merge Sort Pattern - Divide and Conquer
        // Base condition: If the list is empty or has only one node, return it.
        if(head==null || head.next==null){
            return head;
        }
        // Step 1: Find the middle of the linked list
        ListNode slow=head;
        ListNode fast=head.next;
        // When the loop ends, slow points to the last node of the first half
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // Step 2: Divide the list into two halves
        ListNode first=head; // First half starts from head
        ListNode second = slow.next; // Second half starts after slow
        slow.next=null; // Disconnect the two halves
        // Step 3: Recursively sort both halves
        // Each call returns the head of its sorted linked list
        ListNode First = sortList(first);
        ListNode Second = sortList(second);
        // Step 4: Merge the two sorted halves
        ListNode Merge=merge(First,Second);
    return Merge;  // Return the head of the merged sorted list
    }
    private ListNode merge(ListNode first,ListNode second){
        // Pointers to traverse both sorted lists
        ListNode lst1=first;
        ListNode lst2=second;
        ListNode mergeNode=new ListNode(0); // Dummy node helps build the merged list
        ListNode current=mergeNode; // Current points to the last node of the merged list
        // Compare nodes while both lists have elements
        while(lst1!=null && lst2!=null){
            // If the first list has the smaller or equal value
            if(lst1.val<=lst2.val){
                current.next=lst1; // Attach the node from the first list
                lst1=lst1.next; // Move lst1 to its next node
                current=current.next; // Move current to the newly attached node
            }
            else{
                current.next=lst2; // Attach the node from the second list
                lst2=lst2.next; // Move lst2 to its next node
                current=current.next; // Move current to the newly attached node
            }
        }
        // Attach the remaining nodes from the first list, if any
        if(lst1!=null){
            current.next=lst1;
        }
        // Otherwise, attach the remaining nodes from the second list
        else if(lst2!=null){
            current.next=lst2;
        }
    return mergeNode.next; // Return the merged list, skipping the dummy node
    }
}

/*
Time Complexity: O(n log n)
- The list is divided into halves, giving log n levels.
- Each level performs O(n) work to merge the lists.

Space Complexity: O(log n)
- Recursive calls use the call stack.
- The merge operation itself uses O(1) auxiliary space.

Example:
        // ORIGINAL CALL
        first  = 4 → 2
        second = 1 → 3

        First = sortList(first)
            |
            |-- Inside sortList(4 → 2)
            |       first  = 4
            |       second = 2
            |
            |       First = sortList(4)  → returns 4
            |       Second = sortList(2) → returns 2
            |
            |       Merge = merge(4, 2)  → 2 → 4
            |       return Merge        → 2 → 4
            |
            └── Original First receives 2 → 4


        Second = sortList(second)
            |
            |-- Inside sortList(1 → 3)
            |       first  = 1
            |       second = 3
            |
            |       First = sortList(1)  → returns 1
            |       Second = sortList(3) → returns 3
            |
            |       Merge = merge(1, 3)  → 1 → 3
            |       return Merge        → 1 → 3
            |
            └── Original Second receives 1 → 3


        // ORIGINAL CALL RESUMES

        Merge = merge(First, Second)
            = merge(2 → 4, 1 → 3)
            = 1 → 2 → 3 → 4

        return Merge → LeetCode
*/