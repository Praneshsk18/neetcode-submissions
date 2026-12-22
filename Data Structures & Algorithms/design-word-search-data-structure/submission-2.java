class WordDictionary {
    Node root;
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            if(curr.get(word.charAt(i))==null){
                curr.put(word.charAt(i));
            }
            curr = curr.get(word.charAt(i));
        }
        curr.setend();
    }

    public boolean search(String word) {
        return find(0,word,root);
    }

    private boolean find(int index,String word,Node node){
        if(index==word.length()){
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
        if(node.get(word.charAt(index))!=null){
            return find(index+1,word,node.get(word.charAt(index)));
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
    Node get(char c){
        return arr[c - 'a'];
    }
    Node get(int i){
        return arr[i];
    }
    void put(Character c){
        arr[c - 'a'] = new Node();
    }
    void setend(){
        flag = true;
    }
    boolean isend(){
        return flag;
    }
}