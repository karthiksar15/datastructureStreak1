public class Dec24265 {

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
        Dec24265 dec = new Dec24265();
        TreeNode node1 = dec.new TreeNode(5);
        TreeNode node2 = dec.new TreeNode(3);
        TreeNode node3 = dec.new TreeNode(9);
        node1.left = node2;
        node1.right = node3;
        TreeNode node7 = dec.new TreeNode(1);
        TreeNode node8 = dec.new TreeNode(4);
        node2.left = node7;
        node2.right = node8;
        System.out.println("deleteNode--->" + dec.deleteNode(node1, 3).val);
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null)
            return root;
        TreeNode parent = null;
        TreeNode curr = root;
        while (curr != null && curr.val != key) {
            parent = curr;
            if (key > curr.val) {
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }
        if (curr == null)
            return root;
        if (curr.left == null || curr.right == null) {
            TreeNode child = (curr.left != null) ? curr.left : curr.right;
            if (parent == null)
                return child;
            if (parent.left == curr) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        } else {
            TreeNode par = null;
            TreeNode delNode = curr;
            curr = curr.right;
            while (curr.left != null) {
                par = curr;
                curr = curr.left;
            }
            if (par != null) {
                par.left = curr.right;
                curr.right = delNode.right;
            }
            curr.left = delNode.left;
            if (parent == null)
                return curr;
            if (parent.left == delNode) {
                parent.left = curr;
            } else {
                parent.right = curr;
            }
        }
        return root;
    }
}
