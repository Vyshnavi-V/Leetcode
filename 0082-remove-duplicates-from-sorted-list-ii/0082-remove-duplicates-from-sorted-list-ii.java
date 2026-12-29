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
    public ListNode deleteDuplicates(ListNode head) {
        // Brute Force Approach
        HashMap<Integer,Integer> map = new HashMap<>();
        ListNode current=head;
        // Step 1: Store the frequency of each value
        while(current!=null){
            // Traverse the linked list and count occurrences
            map.put(current.val,map.getOrDefault(current.val,0)+1);
            current=current.next;
        }
        current=head;
        ListNode dummy=new ListNode(0); // Create a dummy node 
        dummy.next=head;
        ListNode temp=dummy; // temp points to the last node retained in the result
        // Step 2: Traverse the list again
        while(current!=null){
            // If the value occurs more than once, skip this node
            if(map.get(current.val)>1){
                current=current.next;
            }
            // Keep the node because its value occurs only once
            else{
                temp.next=current;
                temp=current; // Move temp to the retained node
                current=current.next; // Move to the next node
            }
        }
        temp.next=null; // Disconnect any remaining duplicate nodes at the end
    return dummy.next; // Return the updated list, skipping the dummy node
    }
}

/*
Time Complexity: O(n)
- First traversal counts frequencies.
- Second traversal builds the result.

Space Complexity: O(n)
- HashMap stores the frequency of each distinct value.
*/