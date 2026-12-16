class WordDictionary {
    class TrieNode{
        TrieNode [] child = new TrieNode[26];
        boolean end = false;
    }
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;
        for(Character c: word.toCharArray()){
            int i = c-'a';
            if(current.child[i]==null){
            current.child[i] = new TrieNode();
            }
            current = current.child[i];
        }
        current.end = true;

    }

    public boolean search(String word) {
        return dfs(word,0,root);

    }

    boolean dfs(String word,int index, TrieNode node){
        if(index==word.length()){
            return node.end;
        }
        if(word.charAt(index) == '.'){
            for(TrieNode n:node.child){
                if(n!=null && dfs(word,index+1,n)){
                    return true;
                }
            }
                    return false;
        }
    int f= word.charAt(index)-'a';
        if(node.child[f] == null){
            return false;
        }
       return dfs(word,index+1,node.child[f]);

    }
}
