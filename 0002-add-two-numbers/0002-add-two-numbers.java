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

    ListNode ans ;

    Solution(){
        ans = new ListNode();
    }

    public void addNode(int val){
        ListNode newNode = new ListNode(val,null);
        ListNode t = ans ;
        while(t.next != null) t = t.next ;
        t.next = newNode ;
        return;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode t1 = l1 ;
        ListNode t2 = l2 ;
        int carry = 0 ;
        while(t1 != null && t2 != null){
            int temp = t1.val +t2.val +carry;
            if(temp > 9){
                carry = 1;
                temp-=10;
            }else{
                carry = 0 ;
            }
            addNode(temp);
            t1 = t1.next ;
            t2 = t2.next ;
        }
        while(t1 != null){
            int temp = t1.val + carry ;
            if(temp > 9){
                carry = 1 ;
                temp-=10;
            }else{
                carry = 0 ;
            }
            addNode(temp);
            t1 = t1.next ;
        }
        while(t2 != null){
            int temp = t2.val + carry ;
            if(temp > 9){
                carry = 1 ;
                temp-=10;
            }else{
                carry = 0 ;
            }
            addNode(temp);
            t2 = t2.next ;
        }
        if(carry == 1) addNode(1);
        return ans.next ;
    }
}