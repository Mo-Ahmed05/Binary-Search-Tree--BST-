public class Test {
    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();

        // Insert method
        int[] keys = {7, 4, 8, 3, 11, 5, 4, 16, 1}; // 4 is repeated
        for (int key : keys) {
            tree.insert(key);
        }
        tree.preorder(tree.root);
        System.out.println();

        // 2 children case
        tree.deleteKey(4);
        tree.preorder(tree.root);
        System.out.println();

        // 1 child case
        tree.deleteKey(3);
        tree.preorder(tree.root);
        System.out.println();

        // 0 child case
        tree.deleteKey(16);
        tree.preorder(tree.root);
        System.out.println();

        // The key not in the tree
        tree.deleteKey(100);
    }
}