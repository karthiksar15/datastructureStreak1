import java.util.*;

public class Dec25268 {

    static class TrieNode {
        Map<Character, TrieNode> children;
        boolean isWord;

        public TrieNode() {
            children = new HashMap<>();
            isWord = false;
        }
    }

    static class WordDictionary {

        private TrieNode node;

        public WordDictionary() {
            node = new TrieNode();
        }

        public void addWord(String word) {
            TrieNode cur = node;
            for (Character c : word.toCharArray()) {
                cur.children.putIfAbsent(c, new TrieNode());
                cur = cur.children.get(c);
            }
            cur.isWord = true;
        }

        public boolean search(String word) {
            Queue<TrieNode> q = new LinkedList<>();
            q.offer(node);
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                int size = q.size();

                if (size == 0)
                    return false;

                for (int j = 0; j < size; j++) {
                    TrieNode node = q.poll();
                    if (c == '.') {
                        for (TrieNode child : node.children.values()) {
                            q.offer(child);
                        }
                    } else {
                        TrieNode next = node.children.get(c);
                        if (next != null) {
                            q.offer(next);
                        }
                    }
                }
            }
            while (!q.isEmpty()) {
                if (q.poll().isWord) {
                    return true;
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        WordDictionary word = new WordDictionary();
        word.addWord("karthi");
        System.out.println("serach--->" + word.search("karthi"));
    }

}
