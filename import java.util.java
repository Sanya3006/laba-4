import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinaryTree {
    Node root;

    void preOrder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    void inOrder(Node node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    void postOrder(Node node) {
        if (node == null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + " ");
    }

    void levelOrder() {
        if (root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node current = q.poll();
            System.out.print(current.data + " ");
            if (current.left != null) q.add(current.left);
            if (current.right != null) q.add(current.right);
        }
    }

    int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    boolean isFull(Node node) {
        if (node == null) return true;
        if (node.left == null && node.right == null) return true;
        if (node.left != null && node.right != null) {
            return isFull(node.left) && isFull(node.right);
        }
        return false;
    }

    Node insertBST(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data) {
            node.left = insertBST(node.left, data);
        } else if (data > node.data) {
            node.right = insertBST(node.right, data);
        }
        return node;
    }

    Node sortedArrayToBST(int[] arr, int start, int end) {
        if (start > end) return null;
        int mid = (start + end) / 2;
        Node node = new Node(arr[mid]);
        node.left = sortedArrayToBST(arr, start, mid - 1);
        node.right = sortedArrayToBST(arr, mid + 1, end);
        return node;
    }

    void insertLevelOrder(int data) {
        if (root == null) {
            root = new Node(data);
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node current = q.poll();
            if (current.left == null) {
                current.left = new Node(data);
                break;
            } else {
                q.add(current.left);
            }
            if (current.right == null) {
                current.right = new Node(data);
                break;
            } else {
                q.add(current.right);
            }
        }
    }

    void deleteDeepest(Node deepest) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node current = q.poll();
            if (current.left != null) {
                if (current.left == deepest) {
                    current.left = null;
                    return;
                } else {
                    q.add(current.left);
                }
            }
            if (current.right != null) {
                if (current.right == deepest) {
                    current.right = null;
                    return;
                } else {
                    q.add(current.right);
                }
            }
        }
    }

    void delete(int key) {
        if (root == null) return;
        if (root.left == null && root.right == null) {
            if (root.data == key) root = null;
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        Node keyNode = null, current = null;

        while (!q.isEmpty()) {
            current = q.poll();
            if (current.data == key) keyNode = current;
            if (current.left != null) q.add(current.left);
            if (current.right != null) q.add(current.right);
        }

        if (keyNode != null) {
            int deepestValue = current.data;
            deleteDeepest(current);
            keyNode.data = deepestValue;
        }
    }

    void printTree(Node node, String prefix, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.data);
            printTree(node.left, prefix + (isLeft ? "│   " : "    "), true);
            printTree(node.right, prefix + (isLeft ? "│   " : "    "), false);
        }
    }

    void visualize() {
        System.out.println("Дерево:");
        printTree(root, "", false);
    }
}

class Visual {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        System.out.println("1. Базовые обходы:");
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.print("Прямой: ");
        tree.preOrder(tree.root);
        System.out.print("\nЦентрированный: ");
        tree.inOrder(tree.root);
        System.out.print("\nОбратный: ");
        tree.postOrder(tree.root);
        System.out.print("\nПоуровневый: ");
        tree.levelOrder();
        System.out.println("\nВысота: " + tree.height(tree.root));

        System.out.println("\n2. Полное дерево:");
        BinaryTree fullTree = new BinaryTree();
        fullTree.root = new Node(10);
        fullTree.root.left = new Node(20);
        fullTree.root.right = new Node(30);
        fullTree.root.left.left = new Node(40);
        fullTree.root.left.right = new Node(50);
        fullTree.root.right.left = new Node(60);
        fullTree.root.right.right = new Node(70);

        System.out.println("Полное? " + fullTree.isFull(fullTree.root));
        fullTree.visualize();

        System.out.println("\n3. Дерево поиска:");
        BinaryTree bst = new BinaryTree();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            bst.root = bst.insertBST(bst.root, val);
        }
        System.out.print("Центрированный (отсортирован): ");
        bst.inOrder(bst.root);
        System.out.println();
        bst.visualize();

        System.out.println("\n4. Сбалансированное дерево:");
        int[] sorted = {10, 20, 30, 40, 50, 60, 70};
        BinaryTree balTree = new BinaryTree();
        balTree.root = balTree.sortedArrayToBST(sorted, 0, sorted.length - 1);
        balTree.visualize();
        System.out.println("Высота: " + balTree.height(balTree.root));

        System.out.println("\n5. Вставка и удаление по уровню:");
        BinaryTree levelTree = new BinaryTree();
        for (int i = 1; i <= 7; i++) {
            levelTree.insertLevelOrder(i);
        }
        System.out.print("До удаления: ");
        levelTree.levelOrder();
        System.out.println();
        levelTree.visualize();

        levelTree.delete(3);
        System.out.print("После удаления 3: ");
        levelTree.levelOrder();
        System.out.println();
        levelTree.visualize();
    }
}