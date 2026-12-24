
public class Dec24264 {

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
        Dec24264 dec = new Dec24264();
        TreeNode node1 = dec.new TreeNode(5);
        TreeNode node2 = dec.new TreeNode(3);
        TreeNode node3 = dec.new TreeNode(9);
        node1.left = node2;
        node1.right = node3;
        TreeNode node7 = dec.new TreeNode(1);
        TreeNode node8 = dec.new TreeNode(4);
        node2.left = node7;
        node2.right = node8;
        System.out.println("isSubtree--->" + dec.insertIntoBST(node1, 6).val);
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode curr = root;
        if (curr == null)
            return new TreeNode(val);
        while (true) {
            if (val > curr.val) {
                if (curr.right == null) {
                    curr.right = new TreeNode(val);
                    return root;
                }
                curr = curr.right;
            } else if (val < curr.val) {
                if (curr.left == null) {
                    curr.left = new TreeNode(val);
                    return root;
                }
                curr = curr.left;
            }
        }
    }

}
