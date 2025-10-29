class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

class detectCycle {
    public boolean detectCycle(Node head) {
        Node slow = head;
        Node fast = head;

        // Floyd’s Tortoise and Hare algorithm
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true; // cycle found
            }
        }
        return false; // no cycle
    }

    public static void main(String[] args) {
        // ✅ Create nodes manually
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // ✅ Create a cycle: last node points to the 2nd node
        head.next.next.next.next.next = head.next;

        // ✅ Test
        detectCycle sol = new detectCycle();
        System.out.println(sol.detectCycle(head)); // Output: true

        // ✅ Break the cycle for a no-cycle test
        head.next.next.next.next.next = null;
        System.out.println(sol.detectCycle(head)); // Output: false
    }
}
