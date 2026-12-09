import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ArrayList<Integer> valores = new ArrayList<>();

        ListNode actual = list1;
        while (actual != null) {
            valores.add(actual.val);
            actual = actual.next;
        }

        actual = list2;
        while (actual != null) {
            valores.add(actual.val);
            actual = actual.next;
        }

        Collections.sort(valores);

        ListNode inicio = new ListNode(0);
        ListNode ultimo = inicio;

        for (int i = 0; i < valores.size(); i++) {
            ultimo.next = new ListNode(valores.get(i));
            ultimo = ultimo.next;
        }

        return inicio.next;
    }
}
