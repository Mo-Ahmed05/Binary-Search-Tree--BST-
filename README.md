# Binary Search Tree (BST) Implementation.

This project provides a custom Java implementation from scratch of a Binary Search Tree (BST) without using the standard Java Collections Framework. It consists of a BinarySearchTree class that manages Node objects, allowing for the organization of integer data.

- The project includes a Test class that demonstrates:
- Building a tree from an array.
- Traversing the tree.
- Handling specific deletion scenarios (nodes with 0, 1, or 2 children).

## Methods
`insert(int key)`: Adds a new integer to the tree. It traverses the tree iteratively to find the correct position. If the tree is empty, the new node becomes the root.

`deleteKey(int key)`: Removes a specific value from the tree. It handles three distinct scenarios:

1. **Leaf Node**: Simply removes the node.
2. **One Child**: Replaces the node with its valid child.
3. **Two Children**: Replaces the node with its In-Order Successor (smallest node in the right subtree) and recursively deletes the duplicate successor.

`preorder(Node root)`: Prints the tree contents using Pre-order Traversal (Root $\rightarrow$ Left $\rightarrow$ Right).

## Helper Methods
`isEmpty()`: Returns true if the root is null.

`inOrderSuc(Node node)`: Finds the in-order successor of a given node (used specifically during the deletion of nodes with two children).

## Edge Cases Handled
**Duplicate Keys**: The `insert` method enforces unique keys. If a user attempts to insert a duplicate value (e.g., inserting `4` twice), the console prints an error message, and the insertion is skipped.

**Non-Existent Keys**: If `deleteKey` is called for a value that does not exist in the tree, it prints a notification ("Key is not in the tree") rather than crashing.

**Root Deletion**: The code specifically checks `if (current == root)` to ensure the root pointer is updated correctly if the root node is deleted.

**Empty Tree**: The `insert` method correctly handles initializing the `root` if the tree is currently empty.