public class SmartLibraryMain {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b3 = new Book(102, "Java Basics", "James", 300.0);
        Book b4 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700.0);

        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        System.out.println("--- 1. Task 1: Remove Duplicates (SLL) ---");
        head = Task1_RemoveDuplicates.removeDuplicates(head);
        System.out.println("Unique Catalog:");
        Task1_RemoveDuplicates.printCatalog(head);
        System.out.println();

        System.out.println("--- 2. Task 2: Recursive Search (Recursion) ---");
        System.out.println("Recursive Search Results for 'data':");
        int matches = Task2_RecursiveSearch.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches);
        System.out.println();

        System.out.println("--- 3. Task 3: Browsing History (DLL) ---");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();

        System.out.println("--- 4. Task 4: Book Return Drop-Box (Stack) ---");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b1);
        dropBox.returnBook(b4);
        dropBox.returnBook(b6);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println();

        System.out.println("--- 5. Task 5: Reservation Waitlist (Queue) ---");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
