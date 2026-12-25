import java.util.HashMap;
import java.util.Map;

public class Dec25269 {

    static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isWord;

        public TrieNode() {
            children = new HashMap<>();
            isWord = false;
        }
    }

    static class Trie {
        TrieNode root;

        Trie() {
            this.root = new TrieNode();
        }

        void addWord(String word) {
            TrieNode curr = root;
            for (Character c : word.toCharArray()) {
                curr.children.putIfAbsent(c, new TrieNode());
                curr = curr.children.get(c);
            }
            curr.isWord = true;
        }
    }

    public static void main(String[] args) {
        String s = "neetcodes";
        String[] dictionary = { "neet", "code", "neetcode" };
        Dec25269 dec = new Dec25269();
        System.out.println("minExtraChar--->" + dec.minExtraChar(s, dictionary));
    }

    public int minExtraChar(String s, String[] dictionary) {
        Trie t = new Trie();
        for (String dict : dictionary) {
            t.addWord(dict);
        }
        int n = s.length();
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1 + dp[i + 1];
            TrieNode curr = t.root;

            for (int j = i; j < n; j++) {
                char c = s.charAt(j);
                if (!curr.children.containsKey(c))
                    break;
                curr = curr.children.get(c);
                if (curr.isWord) {
                    dp[i] = Math.min(dp[i], dp[j + 1]);
                }
            }
        }
        return dp[0];
    }

}
