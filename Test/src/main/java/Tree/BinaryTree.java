package Tree;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        left = null;
        right = null;
    }
}

class ExpressionNode{
    String data;
    ExpressionNode left;
    ExpressionNode right;

    ExpressionNode(String data){
        this.data = data;
        left = null;
        right = null;
    }
}

class ListNode{
    int data;
    ListNode next;

    ListNode(int data){
        this.data = data;
        next = null;
    }
}

public class BinaryTree {


    public static void main(String[] args) {

        Node  root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);

        root.right.left = new Node(40);
        root.right.right = new Node(50);

//        inOrder(root);
//        System.out.println();
//        inOrder1(root);
//        preOrder(root);
//        postOrder(root);

//        System.out.println("countNodes(root): "+countNodes(root));
//        System.out.println("sumOfAllNodes(root): "+sumOfAllNodes(root));

//        System.out.println("maxValueFromBinaryTree(root): "+maxValueFromBinaryTree(root));

//        levelOrder(root);
//        levelOrder2(root);

//        printLeftView(root);

//        printRightView(root);

//        System.out.println( "maxWidthOfBT(root): " + maxWidthOfBT(root));
//        System.out.println( "heightOfBT(root): " +heightOfBT(root));
//        System.out.println( "diameterOfBT(root): " +diameterOfBT(root));
//        System.out.println( "DiameterOfTreeUsingPattern2WithGlobalVariable(root): " +DiameterOfTreeUsingPattern2WithGlobalVariable(root));


//        System.out.println( "maxPathSumBruteForce(root):  " +maxPathSumBruteForce(root));
//        System.out.println( "maxSumOfTreeUsingPattern2WithGlobalVariable(root):  " +maxSumOfTreeUsingPattern2WithGlobalVariable(root));

        // Serialize the Binary Tree
//        List<Integer> list = new ArrayList<>();
//        serializeUsingPreOrder(root, list);
//        list.forEach(l -> System.out.print(l + " "));


        // Deserialize the Binary Tree
//        System.out.println("Now Deserialize");
//        Node node = DeSerializeUsingPreOrder(list);
//        preOrder(node);

//        ExpressionNode root1 = null;
//        root1 = new ExpressionNode("+");
//        root1.left = new ExpressionNode("*");
//        root1.left.left = new ExpressionNode("5");
//        root1.left.right = new ExpressionNode("-4");
//        root1.right = new ExpressionNode("-");
//        root1.right.left = new ExpressionNode("100");
//        root1.right.right = new ExpressionNode("20");
//        System.out.println(evaluate(root1));



        int inorder[] = new int[]{3, 1, 4, 0, 5, 2};
        int preorder[] = new int[]{0, 1, 3, 4, 2, 5};
//        Output: [[0], [1, 2], [3, 4, 5, N]]

        // at a time only one fuction call will work as we are using the shared
        // variable that gives the ArrayIndexOutOfBoundsException: 6
//        inOrder(constructTree(inorder, preorder, 0, preorder.length - 1));
//        preOrder(constructTree(inorder, preorder, 0, preorder.length - 1));


        morrisInOrder(root);

    }

    public static void inOrder(Node root){
       if(root != null){
          inOrder(root.left);
          System.out.print(root.data+" ");
          inOrder(root.right);
       }
    }

    public static void inOrder1(Node root){
        if(root == null)
            return;

            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);

    }

    public static void preOrder(Node root){
        if(root != null){
            System.out.print(root.data+" ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    public static void postOrder(Node root){
        if(root != null){
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data+" ");
        }
    }

    /**
     * count how many nodes are in the Binary Tree
     */
    public static int countNodes(Node root) {

        if(root == null) return 0;

        int leftNodes = countNodes(root.left);
        int rightNodes = countNodes(root.right);

        return leftNodes + rightNodes + 1;

    }

    /**
     * sum of all nodes data in the Binary Tree
     */
    public static int sumOfAllNodes(Node root) {

        if(root == null) return 0;

        int leftNodesSum = sumOfAllNodes(root.left);
        int rightNodesSum = sumOfAllNodes(root.right);

        return leftNodesSum + rightNodesSum + root.data;

    }

    public static int maxValueFromBinaryTree(Node root) {

        if (root == null) return 0;

        int leftMax = maxValueFromBinaryTree(root.left);
        int rightMax = maxValueFromBinaryTree(root.right);

        int max = Math.max(leftMax, rightMax);

        return Math.max(max, root.data);

    }

    public static void levelOrder(Node root){
        if(root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        while(queue.size() > 1){
            Node temp = queue.poll();
            if(temp == null){
                System.out.println();
                queue.add(null);
                continue;
            }else{
                System.out.print(temp.data+" ");
                if(temp.left != null) queue.add(temp.left);
                if(temp.right != null) queue.add(temp.right);
            }


        }
    }

    /**
     *
     * @param root
     */

    public static void levelOrder2(Node root){
        if(root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while(queue.size() > 0){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                Node temp = queue.poll();
                System.out.print(temp.data+" ");
                if(temp.left != null) queue.add(temp.left);
                if(temp.right != null) queue.add(temp.right);
            }
            System.out.println();
        }
    }

    /**
     *
     * @param root
     */

    public static void printLeftView(Node root){
        if(root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while(queue.size() > 0){
            int size = queue.size();
            for(int i = 0; i < size; i++){

                Node temp = queue.poll();
                if(i == 0)
                    System.out.print(temp.data+" ");

                if(temp.left != null) queue.add(temp.left);
                if(temp.right != null) queue.add(temp.right);
            }
            System.out.println();
        }
    }

    /**
     *
     */
    public static void printRightView(Node root){
        if(root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while(queue.size() > 0){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                Node temp = queue.poll();
                if(i == size - 1)
                    System.out.print(temp.data+" ");

                if(temp.left != null) queue.add(temp.left);
                if(temp.right != null) queue.add(temp.right);

            }
        }
    }

    /**
     * Maximum width of Binary Tree
     */
    public static int maxWidthOfBT(Node root){
        if(root == null) return 0;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        int maxWidth = 0 ;
        while(queue.size() > 0){
            int size = queue.size();
            maxWidth = Math.max(maxWidth, size);

            for(int i = 0; i < size; i++){
                Node temp = queue.poll();
                if(temp.left != null) queue.add(temp.left);
                if(temp.right != null) queue.add(temp.right);
            }

        }
        return maxWidth;
    }


    public static int heightOfBT(Node root){
        if(root == null) return 0;
        int leftHeight = heightOfBT(root.left);
        int rightHeight = heightOfBT(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    /**
     *  Diameter is calculating using Order of N Square as for each node to calculate the diameter we need to find height of each subtree ie O(N) calles
     * @param root
     * @return
     */
    public static int diameterOfBT(Node root){
        if(root == null) return 0;

        int leftHeight = heightOfBT(root.left);
        int rightHeight = heightOfBT(root.right);

        int diameter = leftHeight + rightHeight + 1;

       int diameterLeft = diameterOfBT(root.left);
       int diameterRight = diameterOfBT(root.right);

       return Math.max(diameter, Math.max(diameterLeft, diameterRight));
    }

// DiameterOfTreeUsingPattern2WithGlobalVariable  Start
    /**
     * O(1) me
     *  @param root
     * @return
     */

    static int globalDiaMeter = Integer.MIN_VALUE;
    public static int DiameterOfTreeUsingPattern2WithGlobalVariable(Node root){
        diameterOFBTOptimized(root);
        return globalDiaMeter;

    }

    public static int diameterOFBTOptimized(Node root){

        if(root == null) return 0;

        int leftHeight = diameterOFBTOptimized(root.left);
        int rightHeight = diameterOFBTOptimized(root.right);

        globalDiaMeter = Math.max(globalDiaMeter, (leftHeight + rightHeight + 1));
        // if you calculate the diameter as no of edges between two nodes than remove 1 as below
//        globalDiaMeter = Math.max(globalDiaMeter, (leftHeight + rightHeight));

       return 1 + Math.max(leftHeight, rightHeight);
    }


// DiameterOfTreeUsingPattern2WithGlobalVariable  End



    public static int maxPathSumBruteForce(Node root){

        if(root == null) return 0;

        int left = maxRootToLeafSum(root.left);
        int right = maxRootToLeafSum(root.right);

        int maxSumThroughRoot = left + right + root.data;

        int leftMax = maxPathSumBruteForce(root.left);
        int rightMax = maxPathSumBruteForce(root.right);

        return Math.max(maxSumThroughRoot, Math.max(leftMax, rightMax));
    }

    static int maxRootToLeafSum(Node root) {
        if (root == null) return 0;

        return root.data +
                Math.max(maxRootToLeafSum(root.left),
                        maxRootToLeafSum(root.right));
    }

    // improve the above with O(n)

    static int maxSum = Integer.MIN_VALUE;
    public static int maxSumOfTreeUsingPattern2WithGlobalVariable(Node root){
        maxRootToLeafSumOptimized(root);
        return maxSum;

    }
    static int maxRootToLeafSumOptimized(Node root) {
        if (root == null) return 0;

        int left = maxRootToLeafSumOptimized(root.left);
        int right = maxRootToLeafSumOptimized(root.right);

        int currentPath = left + right + root.data;

        maxSum =  Math.max(maxSum, currentPath);

        return Math.max(left, right) + root.data;
    }


    /**
     * Serialize Binary Tee
     *
     */
    public static void serializeUsingPreOrder(Node root, List<Integer> list){

        if(root == null) {
            list.add(-1);
            return;
        }

        list.add(root.data);
        serializeUsingPreOrder(root.left, list);
        serializeUsingPreOrder(root.right, list);
    }

    public static int index = 0;

    public static Node DeSerializeUsingPreOrder(List<Integer> list){

            if(index == list.size()){
                return null;
            }

           int value = list.get(index);
            index++;

            if(value == -1){
                return null;
            }

            Node root = new Node(value);
            root.left = DeSerializeUsingPreOrder(list);
            root.right = DeSerializeUsingPreOrder(list);

            return root;

    }

    //
    private static int evaluate(ExpressionNode root){

        //Empty Tree
        if(root == null) return 0;

        // Leaf node -> Operand
        if(root.left == null && root.right == null){
            return Integer.parseInt(root.data);
        }

        //Postorder evaluations
        int right = evaluate(root.right);
        int left = evaluate(root.left);

        //Apply Operator
        switch(root.data){
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                return left / right;
        }
        throw new IllegalArgumentException("Invalid operator: " + root.data);

    }


//    public static ListNode flatten(Node root, ListNode node){
//
//    if(root == null) return null;
//
//    int data = root.data;
//    node.data = new ListNode(data);
//
//    ListNode node1 = flatten(root.left);
//    ListNode node2 = flatten(root.right);
//
//
//    }

    public static int preIndex = 0;

    public static Node constructTree(int in[], int pre[], int is, int ie){

        // For empty inorder array, return null
        if(is> ie) return null;

        Node root = new Node(pre[preIndex++]);

        int inIndex = 0;

        for(int i= is; i <= ie; i++ ){
            if(in[i]  == root.data) {
                inIndex = i;
                break;
            }
        }// for loop close

       root.left =  constructTree(in, pre, is , inIndex-1);
       root.right = constructTree(in, pre, inIndex+1, ie );

        return root;
    }


    /**
     * MorrisiInorder
     */
    public static void morrisInOrder(Node root){
        Node curr = root;
        while(curr != null){

            if(curr.left ==null){
                System.out.println(curr.data);
                curr = curr.right;
            }else{
               Node IP =  findInOrderPredecessor(curr);

              if(IP.right == null){ // create the virtual thread
                  IP.right = curr;
                  curr = curr.left;
              }else{
                  //remove the virtual thread
                  IP.right = null;
                  System.out.println(curr.data);
                  curr = curr.right;
              }
            }
        }
    }

    private static Node findInOrderPredecessor(Node curr) {
        Node IP= curr.left;
        while(IP.right != null && IP.right != curr){
            IP = IP.right;
        }
        return  IP;
    }


}
