public class LibraryManagementSystem {
    static class Node {
        String bookTitle;
        String author;
        String genre;
        int bookId;
        boolean isAvailable;
        Node next;
        Node prev;

        Node(String bookTitle, String author, String genre, int bookId, boolean isAvailable) {
            this.bookTitle = bookTitle;
            this.author = author;
            this.genre = genre;
            this.bookId = bookId;
            this.isAvailable = isAvailable;
        }
    }

    Node head = null;
    Node tail = null;

    public void addAtBeginning(String bookTitle, String author, String genre, int bookId, boolean isAvailable) {
        Node newNode = new Node(bookTitle, author, genre, bookId, isAvailable);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void addAtEnd(String bookTitle, String author, String genre, int bookId, boolean isAvailable) {
        Node newNode = new Node(bookTitle, author, genre, bookId, isAvailable);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void addAtPosition(int position, String bookTitle, String author, String genre, int bookId, boolean isAvailable) {
        if (position <= 1 || head == null) {
            addAtBeginning(bookTitle, author, genre, bookId, isAvailable);
            return;
        }
        Node temp = head;
        for (int i = 1; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp.next == null) {
            addAtEnd(bookTitle, author, genre, bookId, isAvailable);
            return;
        }
        Node newNode = new Node(bookTitle, author, genre, bookId, isAvailable);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    public void removeByBookId(int bookId) {
        Node temp = head;
        while (temp != null && temp.bookId != bookId) {
            temp = temp.next;
        }
        if (temp == null) {
            return;
        }
        if (temp == head && temp == tail) {
            head = tail = null;
        } else if (temp == head) {
            head = head.next;
            head.prev = null;
        } else if (temp == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }

    public void searchByTitleOrAuthor(String query) {
        Node temp = head;
        while (temp != null) {
            if (temp.bookTitle.equalsIgnoreCase(query) || temp.author.equalsIgnoreCase(query)) {
                System.out.println(temp.bookId + " | " + temp.bookTitle + " | " + temp.author + " | Available: " + temp.isAvailable);
            }
            temp = temp.next;
        }
    }

    public void updateAvailability(int bookId, boolean status) {
        Node temp = head;
        while (temp != null) {
            if (temp.bookId == bookId) {
                temp.isAvailable = status;
                return;
            }
            temp = temp.next;
        }
    }

    public void displayForward() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.bookId + " | " + temp.bookTitle + " | " + temp.author + " | " + temp.genre + " | Available: " + temp.isAvailable);
            temp = temp.next;
        }
    }

    public void displayReverse() {
        Node temp = tail;
        while (temp != null) {
            System.out.println(temp.bookId + " | " + temp.bookTitle + " | " + temp.author + " | " + temp.genre + " | Available: " + temp.isAvailable);
            temp = temp.prev;
        }
    }

    public int countBooks() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        LibraryManagementSystem lib = new LibraryManagementSystem();
        lib.addAtEnd("Clean Code", "Robert C. Martin", "Programming", 201, true);
        lib.addAtEnd("Effective Java", "Joshua Bloch", "Programming", 202, true);
        lib.addAtBeginning("The Alchemist", "Paulo Coelho", "Fiction", 203, false);
        lib.displayForward();
        System.out.println("Total Books: " + lib.countBooks());
        lib.updateAvailability(203, true);
        lib.searchByTitleOrAuthor("Joshua Bloch");
    }
}
