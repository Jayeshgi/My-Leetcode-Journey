class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
    }
}

class MyLinkedList {

    ListNode head;
    int size;

    public MyLinkedList() {
        head = new ListNode(0);   // Dummy node
        size = 0;
    }

    public int get(int index) {

        if (index < 0 || index >= size) {
            return -1;
        }

        // FIX 1:
        // Since head is a dummy node,
        // start from head.next.
        ListNode curr = head.next;

        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }

        return curr.val;
    }

    public void addAtHead(int val) {

        // FIX 2:
        // Don't do size++ here.
        // addAtIndex() already increases the size.
        addAtIndex(0, val);
    }

    public void addAtTail(int val) {

        // FIX 3:
        // Don't do size++ here either.
        addAtIndex(size, val);
    }

    public void addAtIndex(int index, int val) {

        // FIX 4:
        // LeetCode says if index < 0,
        // insert at head.
        if (index < 0) {
            index = 0;
        }

        if (index > size) {
            return;
        }

        ListNode curr = head;

        // Move to the node BEFORE the insertion position.
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }

        ListNode newNode = new ListNode(val);

        // Standard insertion
        newNode.next = curr.next;
        curr.next = newNode;

        // FIX 5:
        // Increase size ONLY here.
        size++;
    }

    public void deleteAtIndex(int index) {

        if (index < 0 || index >= size) {
            return;
        }

        ListNode curr = head;

        // Move to node BEFORE the one to delete.
        for (int i = 0; i < index; i++) {
            curr = curr.next;
        }

        // Delete node
        curr.next = curr.next.next;

        size--;
    }
}