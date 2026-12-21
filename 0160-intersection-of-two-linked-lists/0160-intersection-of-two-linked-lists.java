/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // Initialize two pointers at the heads of both linked lists
        ListNode a = headA;
        ListNode b = headB;
         // Variables to calculate the lengths of both linked lists
        int lenA=0,lenB=0;
        // Calculate the length of Linked List A
        while(a!=null){
            lenA++;
            a=a.next;
        }
        // Calculate the length of Linked List B
        while(b!=null){
            lenB++;
            b=b.next;
        }
        // Reset both pointers to their respective heads
        a=headA;
        b=headB;
        // If List A is longer, move pointer A forward by the difference in their lengths
        while(lenA>lenB){
            a=a.next;
            lenA--;
        }
        // If List B is longer, move pointer B forward by the difference in their lengths
        while(lenB>lenA){
            b=b.next;
            lenB--;
        }
        // Now both pointers have the same number of nodes remaining. Move both pointers one step at a time until they meet
        while(a!=b){
            a=a.next;
            b=b.next;
        }
    // Return the intersection node. If there is no intersection, both pointers eventually become null
    return a;
    }
}

/*
TIME AND SPACE COMPLEXITY:

1. Calculate the length of List A:
   Time Complexity: O(m)

2. Calculate the length of List B:
   Time Complexity: O(n)

3. Align both pointers:
   Time Complexity: O(|m - n|)

4. Find the intersection:
   Time Complexity: O(min(m, n))

Overall Time Complexity: O(m + n)
Auxiliary Space Complexity: O(1)

m = Length of Linked List A
n = Length of Linked List B
*/