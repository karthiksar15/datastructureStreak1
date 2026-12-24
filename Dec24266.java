import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Dec24266 {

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
        Dec24266 dec = new Dec24266();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(2);
        TreeNode node3 = dec.new TreeNode(3);
        node1.left = node2;
        node1.right = node3;
        TreeNode node4 = dec.new TreeNode(4);
        TreeNode node5 = dec.new TreeNode(5);
        node2.left = node4;
        node2.right = node5;
        TreeNode node6 = dec.new TreeNode(6);
        TreeNode node7 = dec.new TreeNode(7);
        node3.left = node6;
        node3.right = node7;
        System.out.println("deleteNode--->" + dec.levelOrder(node1));
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node != null) {
                    level.add(node.val);
                    if (node.left != null) {
                        q.offer(node.left);
                    }
                    if (node.right != null) {
                        q.offer(node.right);
                    }
                }
            }
            if (level.size() > 0)
                list.add(level);
        }
        return list;
    }

}
