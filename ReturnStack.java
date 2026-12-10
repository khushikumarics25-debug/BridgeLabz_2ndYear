public class ReturnStack {
    private BookNode top;

    public ReturnStack() {
        this.top = null;
    }

    public void returnBook(Book book) {
        BookNode newNode = new BookNode(book);
        newNode.next = top;
        top = newNode;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book returnedBook = top.data;
        top = top.next;
        return returnedBook;
    }

    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }
        return top.data;
    }
}
