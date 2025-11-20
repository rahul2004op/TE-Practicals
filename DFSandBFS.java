package TEPracticals;

class node{
    int val;
    node left;
    node right;
    node (int val){
        this.val=val;
    }

}
public class DFSandBFS {

    public static void preorder(node root){
        if(root==null) return;
        preorder(root.left);
        System.out.print(root.val+ " ");
        preorder(root.right);
    }
    public static void main(String[] args) {
        
    }
    
}
