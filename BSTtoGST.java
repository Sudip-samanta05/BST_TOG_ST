
import java.util.*;

public class BSTtoGST{
  static int sum;
  static class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
      this.val=val;
      left=right=null;
    }
  }
  public static Node insert(Node root,int val){
    if(root==null)return new Node(val);
    if(val<root.val) root.left=insert(root.left, val);
    else root.right=insert(root.right, val);
    return root;
  }
  public static Node creatBST(int arr[]){
    Node root=null;
    for(int val :arr){
      if(val!=-1) root=insert(root, val);
    }
    return root;
  }
  public static void reverseInorder(Node root){
    if(root==null)return;
    reverseInorder(root.right);
    root.val+=sum;
    sum=root.val;
    reverseInorder(root.left);
  }
  public static Node BSTtogst(Node root){
    sum=0;
    reverseInorder(root);
    return root;
  }
   public static void printLevelOrder(Node root) {
        if (root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Node curr = q.poll();
                System.out.print(curr.val + " ");
                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
            //System.out.println();
        }
    }
    public static void printinorder(Node root){
      if(root==null) return;
      printinorder(root.left);
      System.out.println(root.val);
      printinorder(root.right);
    }
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n= sc.nextInt();
      int arr[]=new int[n];
      for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
      }
     Node root=creatBST(arr);
    Node result=BSTtogst(root);
   // if(result!=null){
      //System.out.println(result);
     // printLevelOrder(result);
     printinorder(result);
    
  }
}