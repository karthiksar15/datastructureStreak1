import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Deque;

public class Dec24267 {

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
        Dec24267 dec = new Dec24267();
        TreeNode node1 = dec.new TreeNode(1);
        TreeNode node2 = dec.new TreeNode(2);
        TreeNode node3 = dec.new TreeNode(3);
        node1.left = node2;
        node1.right = node3;
        TreeNode node4 = dec.new TreeNode(4);
        TreeNode node5 = dec.new TreeNode(5);
        node2.right = node4;
        node3.right = node5;
        System.out.println("deleteNode--->" + dec.rightSideView(node1));
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();

                if (node != null) {
                    if (i == size - 1) {
                        result.add(node.val);
                    }
                    if (node.left != null)
                        q.add(node.left);
                    if (node.right != null)
                        q.add(node.right);
                }
            }
        }
        return result;
    }

}
