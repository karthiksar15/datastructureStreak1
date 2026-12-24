
public class Dec24263 {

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
        Dec24263 dec = new Dec24263();
        TreeNode node1 = dec.new TreeNode(5);
        TreeNode node2 = dec.new TreeNode(3);
        TreeNode node3 = dec.new TreeNode(8);
        node1.left = node2;
        node1.right = node3;
        TreeNode node7 = dec.new TreeNode(1);
        TreeNode node8 = dec.new TreeNode(4);
        node2.left = node7;
        node2.right = node8;
        TreeNode node4 = dec.new TreeNode(7);
        TreeNode node5 = dec.new TreeNode(9);
        TreeNode node6 = dec.new TreeNode(2);
        node3.left = node4;
        node3.right = node5;
        node7.right = node6;
        System.out.println("isSubtree--->" + dec.lowestCommonAncestor(node1, node2, node8).val);
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p.val > curr.val && q.val > curr.val) {
                curr = curr.right;
            } else if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            } else {
                return curr;
            }
        }
        return null;
    }
}
