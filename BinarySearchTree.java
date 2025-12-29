class Node {
    Node left;      // Points to the "left" subtree
    int key;        // Data
    Node right;     // Points to the "right" subtree

    Node(Node left, int key, Node right) {
        this.left = left;
        this.key = key;
        this.right = right;
    }
}

public class BinarySearchTree {
    Node root;
    int size;

    // Constructor to initialize keys for the BST
    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    // Method 1: to check if the BST is empty
    public boolean isEmpty() {
        return (root == null);
    }

    // Method 2: to insert a key
    public void insert(int key) {
        Node newNode = new Node(null, key, null);

        if (isEmpty()) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;
        Node parent = null;

        // Find the node to add the key
        while (current != null) {
            parent = current;

            if (key > current.key) current = current.right;
            else if (key < current.key) current = current.left;
            else {
                System.out.println("key: " + key + ", is not a unique key!");
                return;
            }
        }
        // Link the new node
        if (key > parent.key) parent.right = newNode;
        else parent.left = newNode;

        size++;
    }   

    // Method 3: to delete a key from the BST
    public void deleteKey(int key) {
        Node current = root;
        Node parent = null;

        // To find the key
        while (current != null && current.key != key) { // Tracking if the node is null and if we found the key
            parent = current;
            if (key > current.key) current = current.right;
            else current = current.left;
        }
        // Check if the key is not exsited
        if (current == null) System.out.println("Key: " + key + ", is not in the tree!");

        // Check for 2 Children Case
        else if (current.left != null && current.right != null) {
            
            Node successor = inOrderSuc(current);   // Points to successor
            
            int successorKey = successor.key;
            deleteKey(successor.key);               // Delete the successor + Decrease the size by 1
            current.key = successorKey;             // Replace current key
        }
        
        // Check for 0 or 1 Child Case
        else {
            Node child = (current.left != null) ? current.left : current.right; // Child could be NULL
            if (current == root) root = child;
            else if (current == parent.left) parent.left = child;
            else parent.right = child;
            
            size--;
        }
    }

    // Method 4: to find the inorder successor
    public Node inOrderSuc(Node node) {
        Node current = node.right;

        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Method 5: to travers the tree with "preorder" method
    public void preorder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
}