class Solution {
    public static int countSubs(String s) {
        int n = s.length();
        Trie trie = new Trie();
        int count  = 0;
        for(int i=0;i<n;i++){
            Trie node = trie;
            for(int j=i;j<n;j++){
                char c = s.charAt(j);
                if(!node.containsKey(c)){
                    node.insert(c, new Trie());
                    count++;
                }
                node = node.get(c);
            }
        }
        return count;
    }
}
class Trie{
    
    Trie[] links;
    
    public Trie(){
        this.links = new Trie[26];
    }
    
    public void insert(char c, Trie trie){
        links[c-'a'] = trie;
    }
    
    public boolean containsKey(char c){
        return links[c-'a']!=null;
    }
    
    public Trie get(char c){
        return links[c-'a'];
    }
}
