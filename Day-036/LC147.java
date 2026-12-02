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
    public ListNode insertionSortList(ListNode head) {
        ListNode temp = head;
        int size = 0;

        while(temp != null) {
            size++;
            temp = temp.next;
        }

        int arr[] = new int[size];

        temp = head;
        int i = 0;

        while(temp != null) {
            arr[i] = temp.val;
            i++;
            temp = temp.next;
        }

        Arrays.sort(arr);

        i = 0;
        temp = head;

        while(temp != null) {
            temp.val = arr[i];
            i++;
            temp = temp.next;
        }

        return head;
    }
}