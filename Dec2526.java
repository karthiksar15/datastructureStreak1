public class Dec2526 {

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
        Dec2526 dec = new Dec2526();
        TreeNode node1 = dec.new TreeNode(2);
        TreeNode node2 = dec.new TreeNode(1);
        TreeNode node3 = dec.new TreeNode(3);
        node1.left = node2;
        node1.right = node3;
        System.out.println("kthSmallest--->" + dec.kthSmallest(node1, 3));
    }

    public int kthSmallest(TreeNode root, int k) {
        TreeNode curr = root;
        int res = -1;
        while (curr != null) {
            if (curr.left == null) {
                k--;
                if (k == 0)
                    res = curr.val;
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr)
                    pred = pred.right;
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    k--;
                    if (k == 0)
                        res = curr.val;
                    curr = curr.right;
                }
            }

        }
        return res;
    }

}
