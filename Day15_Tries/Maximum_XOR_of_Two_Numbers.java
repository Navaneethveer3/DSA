class Solution {
    public int findMaximumXOR(int[] nums) {
        int n = nums.length;
        Trie trie = new Trie();
        for(int i : nums){
            trie.insert(i);
        }
        int maxXOR = 0;
        for(int i : nums){
            int XOR = trie.max(i);
            maxXOR = Math.max(maxXOR, XOR);
        }
        return maxXOR;
    }
}
class Trie{

    TrieNode root;

    public Trie(){
        this.root = new TrieNode();
    }

    public void insert(int num){
        TrieNode cur = root;
        for(int i=31;i>=0;i--){
            int bit = (num>>i) & 1;
            if(!cur.containsKey(bit)){
                cur.put(bit, new TrieNode());
            }
            cur = cur.get(bit);
        }
    }

    public int max(int num){
        TrieNode cur = root;
        int maximum = 0;
        for(int i=31;i>=0;i--){
            int bit = (num>>i) & 1;
            if(cur.containsKey(1-bit)){
                maximum = (1<<i) | maximum;
                cur = cur.get(1-bit);
            }
            else{
                cur = cur.get(bit);
            }
        }
        return maximum;
    }

    class TrieNode{
        TrieNode[] children;
        TrieNode(){
            this.children = new TrieNode[2];
        }

        public boolean containsKey(int bit){
            return children[bit]!=null;
        }

        public void put(int bit, TrieNode node){
            children[bit] = node;
        }

        public TrieNode get(int bit){
            return children[bit];
        }
    }
}
