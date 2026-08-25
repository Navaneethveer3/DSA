class Solution {
    public int[] maximizeXor(int[] nums, int[][] queries) {
        int n = queries.length;
        Arrays.sort(nums);
        int[][] q = new int[n][3];
        for(int i=0;i<n;i++){
            q[i][0] = queries[i][0];
            q[i][1] = queries[i][1];
            q[i][2] = i;
        }
        Arrays.sort(q,(a,b)->Integer.compare(a[1],b[1]));
        Trie trie = new Trie();
        int j = 0;
        int[] res = new int[n];
        for(int i=0;i<n;i++){
            while(j<nums.length && nums[j]<=q[i][1]){
                trie.insert(nums[j]);
                j++;
            }
            if(j==0){
                res[q[i][2]] = -1;
            }
            else{
                res[q[i][2]] = trie.max(q[i][0]);
            }
        }
        return res;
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
