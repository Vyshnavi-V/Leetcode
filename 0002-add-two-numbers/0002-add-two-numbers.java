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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Pointers to traverse both linked lists.
        ListNode lst1=l1;
        ListNode lst2=l2;
        ListNode dummy = new ListNode(0); // Dummy node to create the result list.
        ListNode current=dummy; // current points to the last node of the result list.
        // sum stores the addition result.
        // carry stores the carry value from the previous addition.
        int sum=0,carry=0;
        // Continue until both lists are completely traversed and no carry is left.
        while(lst1!=null || lst2!=null || carry!=0){
            sum=carry; // Start with the carry from the previous addition.
             // Add the digit from the first list, if available.
            if(lst1!=null){
                sum+=lst1.val;
                lst1=lst1.next;
            }
            // Add the digit from the second list, if available.
            if(lst2!=null){
                sum+=lst2.val;
                lst2=lst2.next;
            }
            carry=sum/10; // Calculate the carry for the next iteration.
            current.next=new ListNode(sum%10);  // Extract and add the current digit using remainder.
            current=current.next; // Move current to the newly created node.
        }
    return dummy.next; // Return the actual result list
        
    }
}

/*
Time Complexity: O(max(n, m))
- Each node in both lists is visited once.

Space Complexity: O(max(n, m))
- A new linked list is created to store the result.

// Example: l1 = [9], l2 = [9]

        // Iteration 1:
        // sum = 0 + 9 + 9 = 18
        // carry = 18 / 10 = 1
        // digit = 18 % 10 = 8
        // Result: 8
        //
        // Iteration 2:
        // Both lists are null, but carry = 1.
        // sum = 1
        // carry = 1 / 10 = 0
        // digit = 1 % 10 = 1
        // Result: 8 -> 1
        //
        // Final Output: [8, 1] (represents 18)
*/