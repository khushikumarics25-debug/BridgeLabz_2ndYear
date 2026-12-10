public class BinaryTreeInorder {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static void inorderRecursive(Node root) {
        if (root == null) {
            return;
        }
        inorderRecursive(root.left);
        System.out.print(root.data + " ");
        inorderRecursive(root.right);
    }

    public static void inorderIterative(Node root) {
        Node[] stack = new Node[100];
        int top = -1;
        Node current = root;

        while (current != null || top != -1) {
            while (current != null) {
                stack[++top] = current;
                current = current.left;
            }
            current = stack[top--];
            System.out.print(current.data + " ");
            current = current.right;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        inorderRecursive(root);
        System.out.println();
        inorderIterative(root);
    }
}
