class Solution {
    public String longestValidWord(String[] words) {
        int n = words.length;
        Trie trie = new Trie();
        for(String word : words){
            trie.insert(word);
        }
        String longest = "";
        for(String word : words){
            if(trie.isValid(word)){
                if(word.length()>longest.length()){
                    longest = word;
                }
                else if(word.length()==longest.length() && word.compareTo(longest)<0){
                    longest = word;
                }
            }
        }
        return longest;
    }
}
class Trie{
    
    TrieNode root;
    
    public Trie(){
        this.root = new TrieNode();
    }
    
    public void insert(String word){
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            int ind = c-'a';
            if(cur.children[ind]==null){
                cur.children[ind] = new TrieNode();
            }
            cur = cur.children[ind];
        }
        cur.isLeaf = true;
    }
    
    public boolean isValid(String word){
        TrieNode cur = root;
        for(char c : word.toCharArray()){
            int ind = c-'a';
            if(cur.children[ind]==null){
                return false;
            }
            cur = cur.children[ind];

            // Every prefix should be a word;
            if(!cur.isLeaf){
                return false;
            }
        }
        return true;
    }
    
    class TrieNode{
        TrieNode[] children;
        boolean isLeaf;
        TrieNode(){
            this.children = new TrieNode[26];
            this.isLeaf = false;
        }
    }
}
