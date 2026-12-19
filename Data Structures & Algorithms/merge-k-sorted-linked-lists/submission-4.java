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
        if (lists == null || lists.length==0){
            return null;
        }
        return divide(lists,0,lists.length-1);
    }
    public ListNode divide(ListNode[] node, int l, int r){
        if(l>r){
            return null;
        }
        else if(l==r){
            return node[l]; 
        }
        int mid = l + (r-l)/2;
        ListNode left = divide(node, l, mid);
        ListNode right =  divide(node, mid+1, r);
        return merge(left, right);
    }

    public ListNode merge(ListNode left, ListNode right){
        ListNode result = new ListNode();
        ListNode curNode = result;
        while(left!=null && right!=null){
            if(left.val>right.val){
                curNode.next = right;
                right = right.next;
            }
            else{
                curNode.next = left;
                left = left.next;
            }
            curNode = curNode.next;
        }
        if(left!=null){
            curNode.next = left;
        }
        else{
            curNode.next = right; 
        }
        return result.next;
    }
}
