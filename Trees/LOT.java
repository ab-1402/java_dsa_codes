import java.util.ArrayList;
import java.util.LinkedList;
import java.util.*;

public class LOT {
        public static int diameterOfTree=0;


    public static void main(String[] args) {
        LOT tree=new LOT();

        TreeNode root=new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);
        root.right.left=new TreeNode(6);
        root.right.right=new TreeNode(7);
        root.left.left.left=new TreeNode(8);
        root.left.left.right=new TreeNode(9);
        root.left.right.left=new TreeNode(10);
        root.left.right.right=new TreeNode(11);
        root.right.left.left=new TreeNode(12);
        root.right.left.right=new TreeNode(13);
        root.right.right.left=new TreeNode(14);
        root.right.right.right=new TreeNode(15);
        tree.inorderTraversal(root);
        System.out.println();
        tree.LevelOrder(root);
        System.out.println("Height Of Tree is :"+(tree.height(root)));
        System.out.println("Diameter Of Tree is:"+(tree.diameter(root)));
        System.out.println("Lowest Common Anccestor of 12 and 15 is :"+(tree.lowestCommonAnccestor(root, 12, 15)).val);
        
    }
    int diameter(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftdiameterr=height(root.left);
        int rightdiameter=height(root.right);

       
        diameterOfTree=Math.max(leftdiameterr+rightdiameter,diameterOfTree);
        return diameterOfTree;


        
    }

    void inorderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        System.out.print(root.val+" -> ");
        inorderTraversal(root.left);
        inorderTraversal(root.right);
    }
    void LevelOrder(TreeNode root){
        if(root==null) return;
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> arr=new ArrayList<>();

        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            arr=new ArrayList<>();
            int levelsize=queue.size();
            for(int i=0;i<levelsize;i++){
                TreeNode node=queue.poll();
                System.out.print(node.val+"=> ");
                arr.add(node.val);
                if(node.left!=null) queue.offer(node.left);
                if(node.right!=null) queue.offer(node.right);

            }
            list.add(arr);


        }
        System.out.println();
        System.out.println("Left View Of Tree");
        for(List l:list){
            System.out.println(l.get(0));
        }
        System.out.println("Right View Of Tree:");
         for(List l:list){
            System.out.println(l.getLast());
        }


    }
    int  height(TreeNode root){
        if(root==null){
            return 0;
        }
        return Math.max(height(root.left),height(root.right)) + 1;


    }

    TreeNode lowestCommonAnccestor(TreeNode root, int p,int q){
        if(root==null || root.val==p || root.val==q){
            return root;

        }
        TreeNode left=lowestCommonAnccestor(root.left, p, q);
        TreeNode right=lowestCommonAnccestor(root.right, p, q);

        if(left!=null && right!=null){
            return root;
        }
        return left!=null?left:right;
    }
  
}
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(){

    }
    TreeNode(int val){
        this.val=val;
        this.left=null;
        this.right=null;

    }

}

