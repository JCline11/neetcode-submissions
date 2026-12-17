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

        if (head.next == null){
            return null;
        }

        ListNode start = head;
        Stack<ListNode> stack = new Stack<>();
        while (head != null){
            stack.push(head);
            head = head.next;
        }
        int index = 1;
        while(index < n){
            stack.pop();
            index++;
        }

        ListNode rem = stack.pop();
        if(!stack.isEmpty()){
            stack.peek().next = rem.next;
        }
        else{
            return start.next;
        }
        return start;
    }
}
