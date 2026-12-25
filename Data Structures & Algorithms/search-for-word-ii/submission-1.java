class Solution {
    List<String> result = new LinkedList<>();
    TrieNode root = new TrieNode();
    char[][] board;
    boolean[][] visited;
    int m;
    int n;
    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        m = board.length;
        n = board[0].length;
        for(String w : words){
            addword(w);
        }
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                char c = board[i][j];
                visited = new boolean[m][n];
                dfs(i,j,new StringBuilder(),root);
            }
        }
        return result;
    }
    private void dfs(int r, int c, StringBuilder sb, TrieNode node){
        if(r < 0 || c < 0 || r==m || c==n){
            return;
        }
        if(visited[r][c]){
            return;
        }
        char ch = board[r][c];
        if(!node.map.containsKey(ch)){
            return;
        }
        sb.append(ch);
        node = node.map.get(ch);
        visited[r][c] = true;
        if(node.flag){
            result.add(sb.toString());
            node.flag = false;
        }
        dfs(r+1,c,sb,node);
        dfs(r,c+1,sb,node);
        dfs(r-1,c,sb,node);
        dfs(r,c-1,sb,node);
        sb.setLength(sb.length()-1);
        visited[r][c] = false;
    }
    private void addword(String word){
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++){
            if(!curr.map.containsKey(word.charAt(i))){
                TrieNode node = new TrieNode();
                curr.map.put(word.charAt(i), node);
            }
            curr = curr.map.get(word.charAt(i));
        }
        curr.flag = true;
    }
}

class TrieNode{
    Map<Character, TrieNode> map;
    boolean flag;
    TrieNode(){
        map = new HashMap<>();
        flag = false;
    }
}