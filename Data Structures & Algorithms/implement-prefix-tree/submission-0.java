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
    Node[] n = new Node[26];
    Boolean flip = false;
    private Node(){}

    Boolean containsChar(Character ch){
        return n[ch - 'a'] != null;
    }
    void put(Character ch){
        Node temp = new Node();
        n[ch - 'a'] = temp;
    }
    Node get(Character ch){
        return n[ch - 'a'];
    }
    void setEnd(){
        flip = true;
    }
    Boolean isEnd(){
        return flip;
    }
}