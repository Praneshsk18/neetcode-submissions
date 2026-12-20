class WordDictionary {
   Node root; 
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            if(curr.node[word.charAt(i) - 'a']==null){
                Node temp = new Node();
                curr.node[word.charAt(i) - 'a'] = temp;
            }
            curr = curr.node[word.charAt(i) - 'a'];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        return find(0, word, root);
    }
    private boolean find(int index, String word, Node node){
        if(index==word.length() - 1){
            if(word.charAt(index)=='.'){
                for(int i = 0; i < 26; i++){
                    if(node.node[i]!=null && node.node[i].isEnd){
                        return true;
                    }
                }
                return false;
            }
            if(node.node[word.charAt(index) - 'a']!=null && node.node[word.charAt(index) - 'a'].isEnd){
                return true;
            }
            return false;
        }
        if(word.charAt(index)=='.'){
            for(int i = 0; i < 26; i++){
                if(node.node[i]!=null && find(index + 1,word,node.node[i])){
                    return true;
                }
            }
            return false;
        }
        if(node.node[word.charAt(index) - 'a'] != null){
            return find(index+1,word,node.node[word.charAt(index) - 'a']);
        }
        return false;
    }
}

class Node{
    Node[] node;
    Boolean isEnd;
    Node(){
        node = new Node[26];
        isEnd = false;
    }
}