class Solution {
    List<String> answer = new ArrayList<>();
    TrieNode root = new TrieNode();
    int m;
    int n;
    char[][] board;
    boolean[][] visited;
    public List<String> findWords(char[][] board, String[] words) {
        for(String w : words){
            addword(w);
        }
        this.board = board;
        m = board.length;
        n = board[0].length;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                char c = board[i][j];
                visited = new boolean[m][n];
                dfs(i,j,new StringBuilder(),root);
            }
        }
        return answer;
    }
    private void addword(String word){
        TrieNode curr = root;
        for(int i = 0; i < word.length(); i++){
            if(!curr.map.containsKey(word.charAt(i))){
                curr.map.put(word.charAt(i), new TrieNode());
            }
            curr = curr.map.get(word.charAt(i));
        }
        curr.flag = true;
    }
    private void dfs(int r, int c, StringBuilder sb, TrieNode node){
        if(r < 0 || c < 0 || r == m || c == n){
            return;
        }
        if(visited[r][c]){
            return;
        }
        char curchar = board[r][c];
        if(!node.map.containsKey(curchar)){
            return;
        }
        TrieNode curNode = node.map.get(curchar);
        sb.append(curchar);
        visited[r][c] = true;
        if(curNode.flag){
            answer.add(sb.toString());
            curNode.flag = false;
        }
        dfs(r+1,c,sb,curNode);
        dfs(r,c+1,sb,curNode);
        dfs(r-1,c,sb,curNode);
        dfs(r,c-1,sb,curNode);
        sb.setLength(sb.length()-1);
        visited[r][c] = false;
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