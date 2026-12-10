public class ReadingHistory {
    HistoryNode head;
    HistoryNode tail;

    public ReadingHistory() {
        this.head = null;
        this.tail = null;
    }

    public void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public boolean removeHistory(int bookId) {
        HistoryNode current = head;
        while (current != null) {
            if (current.data.bookId == bookId) {
                if (current == head && current == tail) {
                    head = null;
                    tail = null;
                } else if (current == head) {
                    head = head.next;
                    head.prev = null;
                } else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        System.out.print("History (Forward): ");
        HistoryNode temp = head;
        while (temp != null) {
            System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
            if (temp.next != null) {
                System.out.print(" <-> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        System.out.print("History (Backward): ");
        HistoryNode temp = tail;
        while (temp != null) {
            System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
            if (temp.prev != null) {
                System.out.print(" <-> ");
            }
            temp = temp.prev;
        }
        System.out.println();
    }
}
