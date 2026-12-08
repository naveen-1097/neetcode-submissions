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
        ListNode node = head;
        int s =0;
        ListNode prev = null;
       

        while(node!=null)
        {

            
            s++;
           // prev = node;
            node = node.next;
            
        }
        if(s-n==0){
            return head.next;
        }
        int i=0;
        node= head;
           while (node != null) {

            if (s - n == i) {
                prev.next = node.next;
                break;
            }

            prev = node;
            node = node.next;
            i++;
        }

            return head;


    }
}
