import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
        this.left = this.right = null;
    }
}

public class BST {

    // 🔹 Insert (LC 701)
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);

        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }

    // 🔹 Search (LC 700)
    public TreeNode searchBST(TreeNode root, int val) {
        if (root == null) return null;

        if (root.val == val) return root;

        if (val < root.val) return searchBST(root.left, val);
        else return searchBST(root.right, val);
    }

    // 🔹 Inorder (L → Root → R)
    public void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    // 🔹 Preorder (Root → L → R)
    public void preorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // 🔹 Postorder (L → R → Root)
    public void postorder(TreeNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val + " ");
    }

    // 🔹 Level Order (BFS)
    public void levelorder(TreeNode root) {
        if (root == null) return;

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            System.out.print(curr.val + " ");

            if (curr.left != null) q.offer(curr.left);
            if (curr.right != null) q.offer(curr.right);
        }
    }
    
    //preorder stack method
    public void preorderStack(TreeNode root) {
    if (root == null) return;

    Stack<TreeNode> stack = new Stack<>();
    stack.push(root);

    while (!stack.isEmpty()) {
        TreeNode curr = stack.pop();
        System.out.print(curr.val + " ");

        // IMPORTANT: push right first
        if (curr.right != null) stack.push(curr.right);
        if (curr.left != null) stack.push(curr.left);
      }
    }
    
    // deletenode 3 cases
    TreeNode deleteNode(TreeNode root, int val) {
    if (root == null) return root;

    if (val < root.val) {
        root.left = deleteNode(root.left, val);
    } 
    else if (val > root.val) {
        root.right = deleteNode(root.right, val);
    } 
    else {
        // case 1 & 2
        if (root.left == null) return root.right;
        if (root.right == null) return root.left;

        // case 3: two children
        TreeNode max = findMax(root.left);
        root.val = max.val; // replace
        root.left = deleteNode(root.left, max.val); // delete duplicate
    }

    return root;
    }
    //delete helper
    TreeNode findMax(TreeNode temp) {
    while (temp.right != null) {
        temp = temp.right;
    }
    return temp;
    }
    
    //LCA- lowest common ancestor
    public TreeNode lca(TreeNode root, int p, int q) {
    if (root == null) return root;
    if (p < root.val && q < root.val) {
        return lca(root.left, p, q);
    }
    if (p > root.val && q > root.val) {
        return lca(root.right, p, q);
    }
    return root;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BST obj = new BST();

        int n = sc.nextInt();
        TreeNode root = null;

        // 🔹 Build BST
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            root = obj.insertIntoBST(root, x);
        }

        // 🔹 Insert new value
        int insertVal = sc.nextInt();
        root = obj.insertIntoBST(root, insertVal);

        // 🔹 Search value
        int searchVal = sc.nextInt();
        TreeNode result = obj.searchBST(root, searchVal);

        // 🔹 Traversals
        System.out.print("Inorder: ");
        obj.inorder(root);
        System.out.println();

        System.out.print("Preorder: ");
        obj.preorder(root);
        System.out.println();

        System.out.print("Postorder: ");
        obj.postorder(root);
        System.out.println();

        System.out.print("Levelorder: ");
        obj.levelorder(root);
        System.out.println();
        
        System.out.print("Preorder (Stack): ");
        obj.preorderStack(root);
        System.out.println();
        
        int deleteVal = sc.nextInt();

        System.out.println("Deleting: " + deleteVal);
        root = obj.deleteNode(root, deleteVal);

        System.out.print("After Deletion (Inorder): ");
        obj.inorder(root);
        System.out.println();
        
        int p = sc.nextInt();
        int q = sc.nextInt();

        TreeNode ans = obj.lca(root, p, q);
        System.out.println("LCA: " + ans.val);
        
        // 🔹 Search result
        if (result != null) {
            System.out.println("Found: " + result.val);
        } else {
            System.out.println("Not Found");
        }
    }
}