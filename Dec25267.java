import java.util.HashMap;
import java.util.Arrays;

public class Dec25267 {

    class TrieNode {
        HashMap<Character, TrieNode> children = new HashMap<>();
        boolean endOfWord = false;
    }

    class PrefixTree {

        private TrieNode root;

        public PrefixTree() {
            root = new TrieNode();
        }

        public void insert(String word) {
            TrieNode cur = root;
            for (char c : word.toCharArray()) {
                cur.children.putIfAbsent(c, new TrieNode());
                cur = cur.children.get(c);
            }
            cur.endOfWord = true;
        }

        public boolean search(String word) {
            TrieNode cur = root;
            for (char c : word.toCharArray()) {
                if (!cur.children.containsKey(c)) {
                    return false;
                }
                cur = cur.children.get(c);
            }
            return cur.endOfWord;
        }

        public boolean startsWith(String prefix) {
            TrieNode cur = root;
            for (char c : prefix.toCharArray()) {
                if (!cur.children.containsKey(c)) {
                    return false;
                }
                cur = cur.children.get(c);
            }
            return true;
        }
    }

    public static void main(String[] args) {
        String[] inputs = { "Trie", "insert", "dog", "search", "dog", "search", "do", "startsWith", "do", "insert",
                "do", "search", "do" };
        Dec25267 dec = new Dec25267();
        System.out.println("fetch words--->" + Arrays.toString(dec.find(inputs)));
    }

    public Boolean[] find(String[] inputs) {
        PrefixTree pf = new PrefixTree();
        Boolean[] res = new Boolean[inputs.length];
        int i = 0;
        for (String inp : inputs) {
            switch (inp) {
                case "insert":
                    pf.insert(inputs[i - 1]);
                    break;
                case "search":
                    res[i] = pf.search(inputs[i - 1]);
                    break;
                case "startsWith":
                    res[i] = pf.startsWith(inputs[i - 1]);
                    break;
            }
            i = i + 1;
        }
        return res;
    }

}
