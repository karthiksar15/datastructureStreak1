import java.util.LinkedList;
import java.util.Queue;

public class Dec24268 {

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
        Dec24268 dec = new Dec24268();
        TreeNode node1 = dec.new TreeNode(2);
        TreeNode node2 = dec.new TreeNode(1);
        TreeNode node3 = dec.new TreeNode(1);
        node1.left = node2;
        node1.right = node3;
        TreeNode node4 = dec.new TreeNode(3);
        TreeNode node5 = dec.new TreeNode(1);
        TreeNode node6 = dec.new TreeNode(5);
        node2.right = node4;
        node3.left = node5;
        node3.right = node6;
        System.out.println("goodNodes--->" + dec.goodNodes(node1));
    }

    record Pair<TreeNode, Integer>(TreeNode key, Integer value) {
    }

    public int goodNodes(TreeNode root) {
        int res = 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, Integer.MIN_VALUE));
        while (!q.isEmpty()) {
            Pair<TreeNode, Integer> pair = q.poll();
            TreeNode node = pair.key();
            int maxVal = pair.value();
            if (node.val >= maxVal) {
                res++;
            }
            if (node.left != null) {
                q.offer(new Pair<>(node.left, Math.max(maxVal, node.val)));
            }
            if (node.right != null) {
                q.offer(new Pair<>(node.right, Math.max(maxVal, node.val)));
            }
        }
        return res;
    }

}
