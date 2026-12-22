class WordDictionary {
    Node root;
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(!curr.contains(c)){
                curr.put(c);
            }
            curr = curr.get(c - 'a');
        }
        curr.setend();
    }

    public boolean search(String word) {
        return find(0,word,root);
    }
    private boolean find(int index, String word, Node node){
        if(word.length()==index){
            return node.isend();
        }
        if(word.charAt(index)=='.'){
            for(int i = 0; i < 26; i++){
                if(node.get(i)!=null && find(index+1,word,node.get(i))){
                    return true;
                }
            }
            return false;
        }
        if(node.contains(word.charAt(index))){
            return find(index+1,word,node.get(word.charAt(index) - 'a'));
        }
        return false;
    }
}

class Node{
    Node[] arr;
    boolean flag;
    Node(){
        arr = new Node[26];
        flag = false;
    }
    boolean contains(char c){
        return arr[c - 'a']!=null;
    }
    void put(char c){
        arr[c - 'a'] = new Node();
    }
    Node get(int i){
        return arr[i];
    }
    void setend(){
        flag = true;
    }
    boolean isend(){
        return flag;
    }
}