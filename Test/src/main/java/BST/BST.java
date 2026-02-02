package BST;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) {
        val = x;
    }
}

public class BST {
    public static void main(String[] args) {
     TreeNode root = new TreeNode(50);
     root.left = new TreeNode(30);
     root.right = new TreeNode(70);
     root.left.left = new TreeNode(20);
     root.left.right = new TreeNode(40);
     root.right.left = new TreeNode(60);
     root.right.right = new TreeNode(80);

//     System.out.println( "searchRecursive(root, 80) : "+searchRecursive(root, 80) );
//     System.out.println( "searchRecursive(root, 1000) : "+searchRecursive(root, 1000) );


//     System.out.println( "searchIterative(root, 80) : "+searchIterative(root, 80) );
//     System.out.println( "searchIterative(root, 1000) : "+searchIterative(root, 1000) );

        insertBSTRecursive(root, 5);
        System.out.println("In Order Traversal After insert 5:");
        inOrderTraversal(root);


        insertBSTIterative(root , 3);
        System.out.println("In Order Traversal After insert 3:");
        inOrderTraversal(root);


//        System.out.println("Pre Order Traversal:");
//        preOrderTraversal(root);
//
//        System.out.println("post Order Traversal:");
//        postOrderTraversal(root);



    }

    /**
     * Search In BST recursive
     * @param root
     * @param target
     * @return
     */
    public static boolean searchRecursive(TreeNode root, int target) {
        if (root == null) return false;

        if ( target == root.val) {
            return true;
        }else if ( target < root.val ) {
           return searchRecursive(root.left, target);
        } else {
           return searchRecursive(root.right, target);
        }
    }

    public static boolean searchIterative(TreeNode root, int target) {

        while (root != null) {
            if ( target == root.val) {
                return true;
            }else if ( target < root.val ) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return false;
    }


    /**
     * insert
     */
    public static TreeNode insertBSTRecursive(TreeNode root, int key) {

        TreeNode newNode = new TreeNode(key);

        if(root == null) {
            return newNode;
        }
        if( key < root.val) {
            root.left = insertBSTRecursive(root.left, key);
        }else{
            root.right = insertBSTRecursive(root.right, key);
        }
        return root;
    }


    public static TreeNode insertBSTIterative(TreeNode root, int key) {

        TreeNode newNode = new TreeNode(key);

        // if tree is empty only this case root will change
        if (root == null) {
            return newNode;
        }

        TreeNode curr = root;
        TreeNode parent = null;

        while(curr != null) {
            parent = curr;

            if (key < curr.val) {
                curr = curr.left;
            } else if(key > curr.val) {
                curr = curr.right;
            }else {
                // duplicate value (ignore or handle as needed)
                return root;
            }
        } // end of while loop

        if (key < parent.val) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }

        return root;
    }

    public static void inOrderTraversal(TreeNode root) {
            if(root == null) return;

            inOrderTraversal(root.left);
            System.out.println(root.val + " ");
            inOrderTraversal(root.right);

    }



    public static void preOrderTraversal(TreeNode root) {
        if(root == null) return;
        System.out.println(root.val + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);

    }

    public static void postOrderTraversal(TreeNode root) {
        if(root == null) return;

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.val + " ");

    }

}
