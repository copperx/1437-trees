public class BinaryTree {
    BTNode root;

    // Driver for the recursive contains
    public boolean contains(int item) {
        return contains(root, item);
    }

    public boolean contains(BTNode node, int item) {
        if(node == null) {
            return false;
        } 
        if(item == node.item) {
            return true;
        }
        else if(item < node.item) {
            return contains(node.left, item);
        } else {
            return contains(node.right, item);
        }
    }

    // Recursive version
    public void insertR(int item) {
        root = insertR(root, item);
    }

    public BTNode insertR(BTNode node, int item) {
        if(node == null) {
            return new BTNode(item, null, null);
        } 
        if(item < node.item) {
            node.left = insertR(node.left, item);
        } else if(item > node.item) {
            node.right = insertR(node.right, item);
        }
        return node;
    }

    public void insert(int item) {
        if(root == null) {
            root = new BTNode(item, null, null);
            return;
        } 
        BTNode current = root;
        while(true) {
            if(item < current.item) {
                if(current.left == null) {
                    current.left = new BTNode(item, null, null);
                    return;
                }
                current = current.left;
            } else if (item > current.item) {
                if(current.right == null) {
                    current.right = new BTNode(item, null, null);
                    return;
                }
                current = current.right;
            } else {
                System.out.println(item + " is already in the tree");
                return;
            }
        }
    }

    // Driver for printPreorder
    public void printPreorder() {
        printPreorder(root);
    }

    public void printPreorder(BTNode n) {
        // Visit node
        System.out.println(n.item);
        // preorder traversal on the left node
        if(n.left != null) {
            printPreorder(n.left);
        }
        // preorder traversal on the right node
        if(n.right != null) {
            printPreorder(n.right);
        }
    }
}