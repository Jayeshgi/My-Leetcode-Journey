import java.util.HashSet;
import java.util.Set;

public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        // Store all nodes of List A
        Set<ListNode> set = new HashSet<>();

        while (headA != null) {
            set.add(headA);
            headA = headA.next;
        }

        // Traverse List B
        while (headB != null) {

            // If this node already exists in the set,
            // then it is the intersection node.
            if (set.contains(headB)) {
                return headB;
            }

            headB = headB.next;
        }

        // No intersection found
        return null;
    }
}