public class ReservationQueue {
    private class StudentNode {
        String studentName;
        StudentNode next;

        StudentNode(String studentName) {
            this.studentName = studentName;
            this.next = null;
        }
    }

    private StudentNode front;
    private StudentNode rear;

    public ReservationQueue() {
        this.front = null;
        this.rear = null;
    }

    public void joinWaitlist(String studentName) {
        StudentNode newNode = new StudentNode(studentName);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }
        String allocatedStudent = front.studentName;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return allocatedStudent;
    }

    public void displayWaitlist() {
        System.out.print("Current Waitlist: ");
        StudentNode temp = front;
        while (temp != null) {
            System.out.print(temp.studentName);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}
