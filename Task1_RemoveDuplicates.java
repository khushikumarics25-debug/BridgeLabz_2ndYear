public class Task1_RemoveDuplicates {
    public static BookNode removeDuplicates(BookNode head) {
        if (head == null) {
            return null;
        }

        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static void printCatalog(BookNode head) {
        BookNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
