class Disjoint {
    int[] parent;
    int[] node;
    int size;

    public Disjoint(int n) {
        parent = new int[n];
        node = new int[n];
        size = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            node[i] = 1;
        }
    }

    public int findParent(int node) {
        if (parent[node] != node) {
            parent[node] = findParent(parent[node]);
        }
        return parent[node];
    }

    public boolean union(int node1, int node2) {
        int parent1 = findParent(node1);
        int parent2 = findParent(node2);
        if (parent1 == parent2)
            return false;
        if (node[parent1] < node[parent2]) {
            int temp = parent1;
            parent1 = parent2;
            parent2 = temp;
        }
        size--;
        node[parent1] += node[parent2];
        parent[parent2] = parent1;
        return true;
    }
}

public class Dec28261 {

    public static void main(String[] args) {
        int n = 5;
        int[][] edges = { { 0, 1 }, { 1, 2 }, { 3, 4 } };
        Dec28261 dec = new Dec28261();
        System.out.println("count-->" + dec.countComponents(n, edges));
    }

    public int countComponents(int n, int[][] edges) {
        Disjoint dis = new Disjoint(n);
        for (int[] e : edges) {
            dis.union(e[0], e[1]);
        }
        return dis.size;
    }

}
