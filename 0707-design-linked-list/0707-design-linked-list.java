class MyLinkedList {
    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;

    public MyLinkedList() {
        head = null;
        tail = null;
    }
    
    public int get(int index) {
        if(head == null || index < 0) {
            return -1;
        }

        Node curr = head;
        int len = 0;

        while(curr != null && len < index) {
            curr = curr.next;
            len++;
        }

        if(curr == null) {
            return -1;
        }

        return curr.val;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);

        if(head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);

        if(head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }
    
    public void addAtIndex(int index, int val) {
        Node newNode = new Node(val);

        if(index < 0) {
            return;
        }

        // if(head == null) {
        //     head = newNode;
        //     tail = newNode;
        //     return;
        // }

        if(index == 0) {
            addAtHead(val);
            return;
        }

        Node curr = head;
        int len = 0;

        while(curr != null && len < index - 1) {
            curr = curr.next;
            len++;
        }

        if(curr == null) {
            return;
        }

        newNode.next = curr.next;
        curr.next = newNode;

        if(newNode.next == null) {
            tail = newNode;
        }
    }
    
    public void deleteAtIndex(int index) {
        if(head == null || index < 0) {
            return;
        }

        if(index == 0) {
            head = head.next;

            if(head == null) {
                tail = null;
            }

            return;
        }

        Node curr = head;
        int len = 0;
 
        while(curr != null && len < index - 1) {
            curr = curr.next;
            len++;
        }

        if(curr == null || curr.next == null) {
            return;
        }

        //tail
        if(curr.next == tail) {
            tail = curr;
        }

        curr.next = curr.next.next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */