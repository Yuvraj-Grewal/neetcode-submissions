class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character> set=new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                if(set.contains(board[i][j])) return false;
                set.add(board[i][j]);
            }
        }

        for(int j=0;j<9;j++){
            HashSet<Character> set=new HashSet<>();
            for(int i=0;i<9;i++){
                if(board[i][j]=='.') continue;
                if(set.contains(board[i][j])) return false;
                set.add(board[i][j]);
            }
        }

        int[] r={0,0,0,3,3,3,6,6,6};
        int[] c={0,3,6,0,3,6,0,3,6};
        for(int k=0;k<9;k++){
            HashSet<Character> set=new HashSet<>();
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    int rf=r[k]+i;
                    int cf=c[k]+j;
                    if(board[rf][cf]=='.') continue;
                    if(set.contains(board[rf][cf])) return false;
                    else set.add(board[rf][cf]);
                }
            }
        }
        return true;
    }
}
