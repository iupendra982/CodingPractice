class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}


class reverseLL {
    Node reverseList(Node head) {
        // code here
        Node prev=null;
        Node curr=head;
        Node next=null;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    public static void main(String[] args) {
        // Create linked list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Reverse it
        reverseLL list = new reverseLL();
        head = list.reverseList(head);

        // Print reversed list
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        // Output: 5 4 3 2 1
    }
}