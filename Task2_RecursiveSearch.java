public class Task2_RecursiveSearch {
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int count = 0;
        String lowerTitle = head.data.title.toLowerCase();
        String lowerQuery = query.toLowerCase();

        if (lowerTitle.contains(lowerQuery)) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }
}
