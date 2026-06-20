class Node {
    int routeId, height;
    Node left, right;

    Node(int routeId) {
        this.routeId = routeId;
        height = 1;
    }
}

class AVLTree {

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int balance(Node n) {
        return (n == null) ? 0 :
                height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left),
                height(x.right)) + 1;

        y.height = Math.max(height(y.left),
                height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int routeId) {

        if (node == null)
            return new Node(routeId);

        if (routeId < node.routeId)
            node.left = insert(node.left, routeId);

        else if (routeId > node.routeId)
            node.right = insert(node.right, routeId);

        else
            return node;

        node.height = 1 + Math.max(
                height(node.left),
                height(node.right));

        int bal = balance(node);

        if (bal > 1 &&
                routeId < node.left.routeId)
            return rightRotate(node);

        if (bal < -1 &&
                routeId > node.right.routeId)
            return leftRotate(node);

        return node;
    }

    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.routeId + " ");
            inorder(root.right);
        }
    }
}

public class TravelFlowAVL {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();
        Node root = null;

        root = tree.insert(root, 105);
        root = tree.insert(root, 101);
        root = tree.insert(root, 120);
        root = tree.insert(root, 110);

        System.out.println(
                "TravelFlow Route Schedule");

        tree.inorder(root);
    }
}