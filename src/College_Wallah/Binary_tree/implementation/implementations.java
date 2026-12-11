package College_Wallah.Binary_tree;

public class implementations {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }

        public static void display(Node root) {
            if (root == null) {
                return;
            }
            System.out.println(root.val + " ");
             if( root.left != null) {
                 System.out.println(root.left.val + " --> ");
             }
              if(root.right != null) {
                  System.out.println(root.right.val + " --> ");
              }
            display(root.left);
            display(root.right);
        }
    public static  int size(Node root){
             if( root == null){
                 return 0;
             }
              return  1+ size(root.left)+size(root.right);
    }
     public  static  void preorder(Node root){
             if(root== null){
                  return;
             }
         System.out.print(root.val+" ");
              preorder(root.left);
               preorder(root.right);
     }
      public static  int max(Node root){
            if( root == null){
                 return 0;
            }
             int a = root.val;
             int b =  max(root.left);
              int c  = max(root.right);
               return Math.max(a,Math.max(b,c));
      }

       public static int  sum(Node root){
              if(root == null){
                   return 0;
              }
                int ans = root.val+sum(root.left)+ sum(root.right);
               return ans;
       }
         public  static  int product(Node root){
             if( root  == null){
                  return 1;
             }
              int ans = root.val*product(root.left)*product(root.right);
              return  ans;
         }
        public static void main(String args[]) {
            Node root = new Node(1);
            Node a = new Node(2);
            Node b = new Node(3);
            root.left = a;
            root.right = b;
            Node c = new Node(4);
            Node d = new Node(5);
            a.left = c;
            a.right = d;
           // display(root);
            // preorder calling
             preorder(root);
            System.out.println();
            System.out.println("Length of the binary tree  : ");
            System.out.print(size(root));
            System.out.println();
            System.out.println("Sum is total tree Node  is : "+  sum(root));
            System.out.println(" product  of  total tree Node  is : "+  product(root));
            System.out.println(max(root));
        }
    }
}