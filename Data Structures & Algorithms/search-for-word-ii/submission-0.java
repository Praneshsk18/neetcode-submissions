class Solution {
    TrieNode root = new TrieNode();
    List<String> result = new LinkedList<>();
    int row = 0;
    int col = 0;
    char[][] board;
    boolean[][] visited;
    public List<String> findWords(char[][] board, String[] words) {
        for(String w : words){
            insertWord(w);
        }
        this.row = board.length;
        this.col = board[0].length;
        this.board = board;
        this.visited = new boolean[row][col];
        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                dfs(i,j,new StringBuilder(),root);
            }
        }
        return result;
    }
    private void dfs(int r, int c, StringBuilder sb, TrieNode trie){
        if(r < 0 || c < 0 || r == row || c == col){
            return;
        }
        if(visited[r][c]){
            return;
        }
        char curChar = board[r][c];
        if(!trie.map.containsKey(curChar)){
            return;
        }
        sb.append(curChar);
        trie = trie.map.get(curChar);
        visited[r][c] = true;
        if(trie.flag){
            result.add(sb.toString());
            trie.flag = false;
        }
        dfs(r,c+1,sb,trie);
        dfs(r+1,c,sb,trie);
        dfs(r-1,c,sb,trie);
        dfs(r,c-1,sb,trie);
        sb.setLength(sb.length()-1);
        visited[r][c] = false;
    }
    private void insertWord(String word){
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++){
            if(!curr.map.containsKey(word.charAt(i))){
                TrieNode temp = new TrieNode();
                curr.map.put(word.charAt(i), temp);
            }
            curr = curr.map.get(word.charAt(i));
        }
        curr.flag = true;
    }
}

class TrieNode{
    Map<Character, TrieNode> map;
    boolean flag;
    TrieNode() {
        map = new HashMap<>();
        flag = false;
    }
}