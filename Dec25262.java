public class Dec25262 {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) {
        Dec25262 dec = new Dec25262();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(4);
        TreeNode node3 = dec.new TreeNode(2);
        TreeNode node4 = dec.new TreeNode(3);
        TreeNode node5 = dec.new TreeNode(3);
        node1.left = node2;
        node2.left = node3;
        node2.right = node4;
        node3.left = node5;
        System.out.println("buildTree--->" + dec.rob(node1));
    }

    public int rob(TreeNode root) {
        int[] result = dfs(root);
        return Math.max(result[0], result[1]);
    }

    public int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] { 0, 0 };
        }
        int[] leftPair = dfs(root.left);
        int[] rightPair = dfs(root.right);
        int withRoot = root.val + leftPair[1] + rightPair[1];
        int withoutRoot = Math.max(leftPair[0], leftPair[1]) + Math.max(rightPair[0], rightPair[1]);
        return new int[] { withRoot, withoutRoot };
    }

}
