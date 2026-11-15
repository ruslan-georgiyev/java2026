public class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp=new ListNode();
        ListNode x=temp;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                x.next=list1;
                list1=list1.next;
            }
            else{
                x.next=list2;
                list2=list2.next;
            }
            x=x.next;
        }
        if(list1!=null){
            x.next=list1;
        }
        else{x.next=list2;}
        return temp.next;
    }
}