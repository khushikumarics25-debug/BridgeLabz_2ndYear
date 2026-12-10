public class InventoryManagementSystem {
    static class Node {
        String itemName;
        int itemId;
        int quantity;
        double price;
        Node next;

        Node(String itemName, int itemId, int quantity, double price) {
            this.itemName = itemName;
            this.itemId = itemId;
            this.quantity = quantity;
            this.price = price;
        }
    }

    Node head = null;

    public void addAtBeginning(String itemName, int itemId, int quantity, double price) {
        Node newNode = new Node(itemName, itemId, quantity, price);
        newNode.next = head;
        head = newNode;
    }

    public void addAtEnd(String itemName, int itemId, int quantity, double price) {
        Node newNode = new Node(itemName, itemId, quantity, price);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void addAtPosition(int position, String itemName, int itemId, int quantity, double price) {
        if (position <= 1 || head == null) {
            addAtBeginning(itemName, itemId, quantity, price);
            return;
        }
        Node newNode = new Node(itemName, itemId, quantity, price);
        Node temp = head;
        for (int i = 1; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void removeByItemId(int itemId) {
        if (head == null) {
            return;
        }
        if (head.itemId == itemId) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.itemId != itemId) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    public void updateQuantity(int itemId, int newQuantity) {
        Node temp = head;
        while (temp != null) {
            if (temp.itemId == itemId) {
                temp.quantity = newQuantity;
                return;
            }
            temp = temp.next;
        }
    }

    public void searchItem(int itemId, String itemName) {
        Node temp = head;
        while (temp != null) {
            if (temp.itemId == itemId || temp.itemName.equalsIgnoreCase(itemName)) {
                System.out.println(temp.itemId + " | " + temp.itemName + " | Qty: " + temp.quantity + " | Price: " + temp.price);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Item not found.");
    }

    public void calculateTotalValue() {
        double total = 0;
        Node temp = head;
        while (temp != null) {
            total += temp.quantity * temp.price;
            temp = temp.next;
        }
        System.out.println("Total Inventory Value: " + total);
    }

    public void sortInventory(boolean byName, boolean ascending) {
        if (head == null || head.next == null) {
            return;
        }
        head = mergeSort(head, byName, ascending);
    }

    private Node mergeSort(Node h, boolean byName, boolean ascending) {
        if (h == null || h.next == null) {
            return h;
        }
        Node middle = getMiddle(h);
        Node nextOfMiddle = middle.next;
        middle.next = null;

        Node left = mergeSort(h, byName, ascending);
        Node right = mergeSort(nextOfMiddle, byName, ascending);

        return sortedMerge(left, right, byName, ascending);
    }

    private Node sortedMerge(Node a, Node b, boolean byName, boolean ascending) {
        if (a == null) return b;
        if (b == null) return a;

        boolean condition;
        if (byName) {
            int cmp = a.itemName.compareToIgnoreCase(b.itemName);
            condition = ascending ? (cmp <= 0) : (cmp >= 0);
        } else {
            condition = ascending ? (a.price <= b.price) : (a.price >= b.price);
        }

        Node result;
        if (condition) {
            result = a;
            result.next = sortedMerge(a.next, b, byName, ascending);
        } else {
            result = b;
            result.next = sortedMerge(a, b.next, byName, ascending);
        }
        return result;
    }

    private Node getMiddle(Node h) {
        Node slow = h;
        Node fast = h;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public void displayAll() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.itemId + " | " + temp.itemName + " | Qty: " + temp.quantity + " | Price: " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        InventoryManagementSystem inv = new InventoryManagementSystem();
        inv.addAtEnd("Keyboard", 101, 10, 750.0);
        inv.addAtEnd("Mouse", 102, 20, 450.0);
        inv.addAtBeginning("Monitor", 103, 5, 12000.0);
        inv.displayAll();
        inv.calculateTotalValue();
        inv.sortInventory(false, true);
        System.out.println("Sorted by Price Ascending:");
        inv.displayAll();
    }
}
