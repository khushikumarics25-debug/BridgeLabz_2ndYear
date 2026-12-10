public class TaskScheduler {
    static class Node {
        int taskId;
        String taskName;
        int priority;
        String dueDate;
        Node next;

        Node(int taskId, String taskName, int priority, String dueDate) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.priority = priority;
            this.dueDate = dueDate;
        }
    }

    Node head = null;
    Node tail = null;
    Node currentTask = null;

    public void addAtBeginning(int taskId, String taskName, int priority, String dueDate) {
        Node newNode = new Node(taskId, taskName, priority, dueDate);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
            currentTask = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    public void addAtEnd(int taskId, String taskName, int priority, String dueDate) {
        Node newNode = new Node(taskId, taskName, priority, dueDate);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
            currentTask = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    public void addAtPosition(int position, int taskId, String taskName, int priority, String dueDate) {
        if (position <= 1 || head == null) {
            addAtBeginning(taskId, taskName, priority, dueDate);
            return;
        }
        Node temp = head;
        for (int i = 1; i < position - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        if (temp == tail) {
            addAtEnd(taskId, taskName, priority, dueDate);
            return;
        }
        Node newNode = new Node(taskId, taskName, priority, dueDate);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void removeByTaskId(int taskId) {
        if (head == null) {
            return;
        }
        if (head == tail && head.taskId == taskId) {
            head = tail = currentTask = null;
            return;
        }
        if (head.taskId == taskId) {
            if (currentTask == head) {
                currentTask = head.next;
            }
            head = head.next;
            tail.next = head;
            return;
        }
        Node temp = head;
        while (temp.next != head && temp.next.taskId != taskId) {
            temp = temp.next;
        }
        if (temp.next.taskId == taskId) {
            if (currentTask == temp.next) {
                currentTask = temp.next.next;
            }
            if (temp.next == tail) {
                tail = temp;
            }
            temp.next = temp.next.next;
        }
    }

    public void viewCurrentAndMoveNext() {
        if (currentTask == null) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("Current Task: " + currentTask.taskId + " | " + currentTask.taskName + " | Priority: " + currentTask.priority + " | Due: " + currentTask.dueDate);
        currentTask = currentTask.next;
    }

    public void displayAll() {
        if (head == null) {
            return;
        }
        Node temp = head;
        do {
            System.out.println(temp.taskId + " | " + temp.taskName + " | Priority: " + temp.priority + " | Due: " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    public void searchByPriority(int priority) {
        if (head == null) {
            return;
        }
        Node temp = head;
        do {
            if (temp.priority == priority) {
                System.out.println(temp.taskId + " | " + temp.taskName + " | Due: " + temp.dueDate);
            }
            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addAtEnd(1, "DSA Assignment", 1, "2026-12-01");
        scheduler.addAtEnd(2, "Java Lab", 2, "2026-12-03");
        scheduler.addAtBeginning(3, "Exam Prep", 1, "2026-11-30");
        scheduler.displayAll();
        System.out.println("---");
        scheduler.viewCurrentAndMoveNext();
        scheduler.viewCurrentAndMoveNext();
        scheduler.removeByTaskId(2);
        System.out.println("Priority 1 Tasks:");
        scheduler.searchByPriority(1);
    }
}
