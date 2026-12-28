package Tree;


class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class HeightOfBinaryTree142 {

    public static int maxDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int ans = 1 + Math.max(
                maxDepth(root.left),
                maxDepth(root.right)
        );

        return ans;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.right = new TreeNode(6);

        System.out.println("Height of Binary Tree: " + maxDepth(root));
    }
}