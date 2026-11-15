public class Main {
    public static void main(String[] args){
        ListNode list1=new ListNode(1,new ListNode(3));
        ListNode list2=new ListNode(1,new ListNode(13));
        System.out.println(list1);
        System.out.println(list2);
        Solution sol=new Solution();
        ListNode list3=sol.mergeTwoLists(list1,list2);

        ListNode temp=list3;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
