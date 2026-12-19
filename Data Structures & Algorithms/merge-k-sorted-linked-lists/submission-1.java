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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode result;
        if(lists.length == 0){
            return null;
        }
        else{
            result = lists[0];
        }

        for(int i=1;i<lists.length;i++){
            result = sortLinkedLists(result, lists[i]);
        }
        return result;
    }
    public ListNode sortLinkedLists(ListNode list1, ListNode list2){
        ListNode result = new ListNode(0);
        ListNode newResult = result;
        ListNode list1Node = list1;
        ListNode list2Node = list2;
        while(list1Node!=null && list2Node!=null){
            if(list1Node.val > list2Node.val){
                newResult.next = list2Node;
                newResult = newResult.next;
                list2Node = list2Node.next;
            }
            else{
                newResult.next = list1Node;
                newResult = newResult.next;
                list1Node = list1Node.next;
            }
        }
        if(list1Node!=null){
            newResult.next = list1Node;
        }else{
            newResult.next = list2Node;
        }
        // while(list1Node!=null){
        //     newResult.next = list1Node;
        //     newResult = newResult.next;
        //     list1Node = list1Node.next;
        // }
        // while(list2Node!=null){
        //     newResult.next = list2Node;
        //     newResult = newResult.next;
        //     list2Node = list2Node.next;
        // }
        return result.next;
    }
}
