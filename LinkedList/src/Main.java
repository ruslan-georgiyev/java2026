import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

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



        LinkedList<Integer> linkedList1 = new LinkedList<>(List.of(1, 3));
        LinkedList<Integer> linkedList2 = new LinkedList<>(List.of(1, 13));
        System.out.println(linkedList1);
        System.out.println(linkedList2);

        LinkedList<Integer> linkedList3 = new LinkedList<>(linkedList1);
        linkedList3.addAll(linkedList2);
        Collections.sort(linkedList3);
        System.out.println(linkedList3);
    }
}
