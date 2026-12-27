package Tree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {

    static class TreeNode{
        int data;
         TreeNode left;
         TreeNode right;

        public TreeNode(int value) {
            this.data = value;
            this.left = null;
            this.right = null;
        }
    }
    public static TreeNode createTree(Scanner sc){


        System.out.println("Enter the value");
        int value = sc.nextInt();

        if(value == -1){
            return null;
        }

        TreeNode root = new TreeNode(value);

        System.out.println("Going to left " + root.data);
        root.left = createTree(sc);

        System.out.println("Going to right " +root.data);
        root.right =   createTree(sc);

        return  root;
    }

    public static void levelOrderTraversal(TreeNode root){
        if(root == null){
            return;
        }


        Queue<TreeNode> q  = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()){
            TreeNode front = q.poll();
            System.out.println(front.data +", ");


            if(front.left != null){
                q.offer(front.left);
            }
            if(front.right != null){
                q.offer(front.right);
            }


        }

    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TreeNode root =  createTree(sc);
        System.out.println("Level Order traversal: ");
        levelOrderTraversal(root);
        sc.close();

    }

}
