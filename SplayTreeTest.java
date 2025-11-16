public class SplayTreeTest {

    // ==============================
    // Node Class
    // ==============================
    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    // ==============================
    // Splay Tree Class
    // ==============================
    static class SplayTree {
        private Node root;

        // Right rotation
        private Node rightRotate(Node x) {
            Node y = x.left;
            x.left = y.right;
            y.right = x;
            return y;
        }

        // Left rotation
        private Node leftRotate(Node x) {
            Node y = x.right;
            x.right = y.left;
            y.left = x;
            return y;
        }

        // Splay Operation
        private Node splay(Node root, int key) {
            if (root == null || root.key == key)
                return root;

            // Key is in left subtree
            if (key < root.key) {
                if (root.left == null) return root;

                // Zig-Zig (Left Left)
                if (key < root.left.key) {
                    root.left.left = splay(root.left.left, key);
                    root = rightRotate(root);
                }
                // Zig-Zag (Left Right)
                else if (key > root.left.key) {
                    root.left.right = splay(root.left.right, key);
                    if (root.left.right != null)
                        root.left = leftRotate(root.left);
                }

                return (root.left == null) ? root : rightRotate(root);
            }

            // Key is in right subtree
            else {
                if (root.right == null) return root;

                // Zag-Zag (Right Right)
                if (key > root.right.key) {
                    root.right.right = splay(root.right.right, key);
                    root = leftRotate(root);
                }
                // Zag-Zig (Right Left)
                else if (key < root.right.key) {
                    root.right.left = splay(root.right.left, key);
                    if (root.right.left != null)
                        root.right = rightRotate(root.right);
                }

                return (root.right == null) ? root : leftRotate(root);
            }
        }

        // Insert Method
        public void insert(int key) {
            if (root == null) {
                root = new Node(key);
                return;
            }

            // Splay the last accessed node to root
            root = splay(root, key);

            if (root.key == key)
                return; // no duplicates

            Node newNode = new Node(key);

            if (key < root.key) {
                newNode.right = root;
                newNode.left = root.left;
                root.left = null;
            } else {
                newNode.left = root;
                newNode.right = root.right;
                root.right = null;
            }

            root = newNode;
        }

        // Search Method
        public boolean search(int key) {
            root = splay(root, key);
            return root != null && root.key == key;
        }
    }

    // ==============================
    // MAIN METHOD (BlueJ REQUIRED)
    // ==============================
    public static void main(String[] args) {
        SplayTree tree = new SplayTree();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);
        tree.insert(5);
        tree.insert(40);

        System.out.println("Search for 10: " + tree.search(10));  // true
        System.out.println("Search for 7: " + tree.search(7));    // false
        System.out.println("Search for 40: " + tree.search(40));  // true
    }
}
