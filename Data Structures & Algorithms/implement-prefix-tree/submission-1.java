class PrefixTree {
    Node root;
    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            if(!curr.containsChar(word.charAt(i))){
                curr.put(word.charAt(i));
            }
            curr = curr.get(word.charAt(i));
        }
        curr.setEnd();
    }

    public boolean search(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            if(!curr.containsChar(word.charAt(i))){
                return false;
            }
            curr = curr.get(word.charAt(i));
        }
        return curr.isEnd();
    }

    public boolean startsWith(String prefix) {
        Node curr = root;
        for(int i = 0; i < prefix.length(); i++){
            if(!curr.containsChar(prefix.charAt(i))){
                return false;
            }
            curr = curr.get(prefix.charAt(i));
        }
        return true;
    }
}

class Node{
    Node[] node = new Node[26];
    Boolean flag = false;
    Boolean containsChar(Character c){
        return node[c - 'a'] != null;
    }
    void put(Character c){
        Node temp = new Node();
        node[c - 'a'] = temp; 
    }
    Node get(Character c){
        return node[c - 'a'];
    }
    Boolean isEnd(){
        return flag;
    }
    void setEnd(){
        flag = true;
    }
}