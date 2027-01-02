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
        // Approach 1
        // Create pointers to traverse both input lists.
        ListNode lst1=l1;
        ListNode lst2=l2;
        // Dummy node to build the result list.
        ListNode dummy = new ListNode(0);
        ListNode current=dummy;
        int sum=0,carry=0;
        // STEP 1: Reverse the first linked list.
        ListNode prev1=null;
        ListNode curr1=lst1;
        while(curr1!=null){
            ListNode nxt = curr1.next; // Store the next node before reversing the link.
            curr1.next=prev1; // Reverse the current node's link.
            // Move prev1 and curr1 forward.
            prev1=curr1; 
            curr1=nxt;
        }
        lst1=prev1; // Update lst1 to point to the reversed list.
        // STEP 2: Reverse the second linked list.
        ListNode prev2=null;
        ListNode curr2=lst2;
        while(curr2!=null){
            ListNode nxt = curr2.next; // Store the next node.
            curr2.next=prev2;  // Reverse the current node's link.
            // Move prev2 and curr2 forward.
            prev2=curr2;
            curr2=nxt;
        }
        lst2=prev2;  // Update lst2 to point to the reversed list.
        // STEP 3: Add both reversed lists.
        while(lst1!=null || lst2!=null || carry!=0){
            sum=carry;  // Start with the carry from the previous addition.
            // Add the digit from the first list.
            if(lst1!=null){
                sum+=lst1.val;
                lst1=lst1.next;
            }
            // Add the digit from the second list.
            if(lst2!=null){
                sum+=lst2.val;
                lst2=lst2.next;
            }
            carry=sum/10; // Calculate the carry.
            current.next=new ListNode(sum%10); // Extract the current digit and create a new node.
            current=current.next; // Move current to the newly created node.
        }
        // STEP 4: Reverse the result list to restore forward order.
        
        ListNode prev3=null;
        ListNode curr3=dummy.next;
        dummy.next=null;
        while(curr3!=null){
            ListNode nxt = curr3.next;
            curr3.next=prev3;
            prev3=curr3;
            curr3=nxt;
        }
        
    return prev3;  // Return the head of the reversed result list.
    }
}
/*
Time Complexity: O(n + m)
- Reverse first list: O(n)
- Reverse second list: O(m)
- Addition: O(max(n, m))
- Reverse result: O(max(n, m))

Auxiliary Space Complexity: O(1)
- Only a constant number of pointers and variables are used.
- Result list requires O(max(n, m)) space.
*/