import java.util.*;

class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
    }
}

public class Main {

    static Node root;

    // HEIGHT
    static int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    // MAX
    static int max(int a, int b) {
        return Math.max(a, b);
    }

    // BALANCE
    static int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    // RIGHT ROTATE
    static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // LEFT ROTATE
    static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // INSERT
    static Node insert(Node node, int key) {
        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // RR
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // LR
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // MAX VALUE NODE (for left subtree)
static Node maxValueNode(Node node) {
    Node current = node;
    while (current.right != null)
        current = current.right;
    return current;
}

// DELETE (DRIFT RULE: LEFT FIRST, THEN RIGHT)
static Node delete(Node root, int key) {
    if (root == null)
        return root;

    // STEP 1: NORMAL BST DELETE
    if (key < root.key)
        root.left = delete(root.left, key);
    else if (key > root.key)
        root.right = delete(root.right, key);
    else {
        // NODE FOUND

        // Case 1: one child or no child
        if (root.left == null || root.right == null) {
            Node temp = (root.left != null) ? root.left : root.right;

            if (temp == null) {
                root = null;
            } else {
                root = temp;
            }
        }
        // Case 2: two children → APPLY DRIFT RULE
        else {
            // PRIORITY: LEFT SUBTREE → get MAX (predecessor)
            Node temp = maxValueNode(root.left);

            // Replace root with predecessor
            root.key = temp.key;

            // Delete the predecessor node
            root.left = delete(root.left, temp.key);
        }
    }

    // If tree had only one node
    if (root == null)
        return root;

    // STEP 2: UPDATE HEIGHT
    root.height = 1 + max(height(root.left), height(root.right));

    // STEP 3: CHECK BALANCE
    int balance = getBalance(root);

    // STEP 4: AVL ROTATIONS (same as before)

    // LL
    if (balance > 1 && getBalance(root.left) >= 0)
        return rightRotate(root);

    // LR
    if (balance > 1 && getBalance(root.left) < 0) {
        root.left = leftRotate(root.left);
        return rightRotate(root);
    }

    // RR
    if (balance < -1 && getBalance(root.right) <= 0)
        return leftRotate(root);

    // RL
    if (balance < -1 && getBalance(root.right) > 0) {
        root.right = rightRotate(root.right);
        return leftRotate(root);
    }

    return root;
}

    // TRAVERSALS
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.key + " ");
        }
    }
    
    // LEVEL ORDER → ARRAY REPRESENTATION
static void showArray() {
    if (root == null) {
        System.out.println("Tree is empty.");
        return;
    }

    Queue<Node> q = new LinkedList<>();
    ArrayList<Integer> arr = new ArrayList<>();

    q.add(root);

    while (!q.isEmpty()) {
        Node current = q.poll();

        if (current != null) {
            arr.add(current.key);
            q.add(current.left);
            q.add(current.right);
        } else {
            arr.add(0); // placeholder for null (like your examples)
        }
    }

    System.out.println("Array Representation:");
    for (int val : arr) {
        System.out.print(val + " ");
    }
    System.out.println();
}

    // PROCESS INPUT LINE
    static void processInput(String line, boolean isInsert) {
        if (line.trim().isEmpty()) return;

        String[] parts = line.trim().split("\\s+");

        for (String p : parts) {
            int num = Integer.parseInt(p);

            if (isInsert)
                root = insert(root, num);
            else
                root = delete(root, num);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nMENU");
                System.out.println("1. Insert nodes");
                System.out.println("2. Delete nodes");
                System.out.println("3. Print Traversals");
                System.out.println("4. 1D Array Representation:");
                System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter numbers (space-separated):");
                    String insertLine = sc.nextLine();
                    processInput(insertLine, true);
                        break;

                case 2:
                        System.out.println("Enter numbers to delete (space-separated):");
                        String deleteLine = sc.nextLine();
                        processInput(deleteLine, false);
                            break;

                case 3:
                    System.out.print("Inorder: ");
                    inorder(root);
                    System.out.println();

                    System.out.print("Preorder: ");
                    preorder(root);
                    System.out.println();

                    System.out.print("Postorder: ");
                    postorder(root);
                    System.out.println();
                    break;

                case 4:
                    showArray();
                    break;

                case 5:
                    return;
            }
        }
    }
}
