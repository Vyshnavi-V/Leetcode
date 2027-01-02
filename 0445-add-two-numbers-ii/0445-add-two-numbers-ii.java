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
        // Stack+Linked List Approach
        ListNode lst1=l1;
        ListNode lst2=l2;
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        // STEP 1: Push all digits of both linked lists into separate stacks.
        while(lst1!=null){
            stack1.push(lst1.val);
            lst1=lst1.next;
        }
        while(lst2!=null){
            stack2.push(lst2.val);
            lst2=lst2.next;
        }
        ListNode result = new ListNode(0); // STEP 2: Create a dummy node to build the result list.
        ListNode current=result;
        int sum=0,carry=0;
        // Continue until both stacks are empty and no carry is left.
        while(!stack1.isEmpty() || !stack2.isEmpty() || carry!=0){
            sum=carry; // Start with the carry from the previous addition.
            // Pop the top digit from the first stack and add it.
            if(!stack1.isEmpty()){
                sum+=stack1.pop();
            }
            // Pop the top digit from the second stack and add it.
            if(!stack2.isEmpty()){
                sum+=stack2.pop();
            }
            carry=sum/10;  // Calculate the carry for the next iteration.
            current.next=new ListNode(sum%10); // Extract the current digit and create a new node.
            current=current.next;  // Move current to the newly created node.
        }
         // STEP 3: Reverse the result list. Addition creates digits in reverse order.
        ListNode prev=null;
        current=result.next;
        while(current!=null){
            ListNode nxt=current.next; // Store the next node before changing the link.
            current.next=prev; // Reverse the current node's link.
            prev=current;
            current=nxt;
        }
        
    return prev;  // Return the head of the final result list.

    }
}

/*
Time Complexity: O(n + m)
Space Complexity: O(n + m)
- Two stacks store the input digits.
- A new linked list stores the result.
*/