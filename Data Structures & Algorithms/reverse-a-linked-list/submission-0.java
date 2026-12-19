//   public class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//   }

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode current = head;
        ListNode prevNode = null;
        while(current!=null){
            ListNode temp = current.next;
            current.next = prevNode;
            prevNode = current;
            current = temp;
        }
        return prevNode;
    }
}
