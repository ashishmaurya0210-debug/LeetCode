class MyLinkedList {
    class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.prev = null;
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
        head.prev = newNode;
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
        newNode.prev = tail;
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
        newNode.prev = curr;

//correction
        if(curr.next != null) {
            curr.next.prev = newNode;
        }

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

            if (head == null) {
                tail = null;
            } else {
                head.prev = null;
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
        Node deleteNode = curr.next;

        curr.next = deleteNode.next;

        if (deleteNode.next != null) {
            deleteNode.next.prev = curr;
        } else {
            tail = curr;
        }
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