class WordDictionary {
    Node root;
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            Character c = word.charAt(i);
            if(!curr.contains(c)){
                curr.put(c);
            }
            curr = curr.get(c);
        }
        curr.setEnd();
    }

    public boolean search(String word) {
        return find(0,word,root);
    }

    private boolean find(int i, String word, Node node){
        if(i==word.length()-1){
            if(word.charAt(i)=='.'){
                for(int j = 0; j < 26; j++){
                    if(node.arr[j]!=null && node.arr[j].isEnd()){
                        return true;
                    }
                }
                return false;
            }
            if(node.get(word.charAt(i))!=null && node.get(word.charAt(i)).isEnd()){
                return true;
            }
            return false;
        }
        if(word.charAt(i)=='.'){
            for(int j = 0; j < 26; j++){
                if(node.arr[j]!=null && find(i+1,word,node.arr[j])){
                    return true;
                }
            }
            return false;
        }
        if(node.get(word.charAt(i))!=null){
            return find(i+1,word,node.get(word.charAt(i)));
        }
        return false;
    }
}

class Node{
    Node[] arr;
    boolean isEnd;
    Node(){
        arr = new Node[26];
        isEnd = false;
    }
    boolean contains(Character c){
        return arr[c - 'a']!=null;
    }
    void put(Character c){
        Node temp = new Node();
        arr[c - 'a'] = temp;
    }
    Node get(Character c){
        return arr[c - 'a'];
    }
    void setEnd(){
        isEnd = true;
    }
    boolean isEnd(){
        return isEnd;
    }
}