class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowsets = new HashSet[9];
        Set<Character>[] colsets = new HashSet[9];
        Set<Character>[] gridsets = new HashSet[9];
        
        for(int i = 0; i < 9; i++){
            rowsets[i] = new HashSet<>();
            colsets[i] = new HashSet<>();
            gridsets[i] = new HashSet<>();

        }
        for(int r = 0; r < 9; r++){
            for(int c = 0; c < 9; c++){
                int grid = (r / 3) * 3 + c / 3;

                char n = board[r][c];
                if(n == '.') continue;
                if(!rowsets[r].add(n) || !colsets[c].add(n) || !gridsets[grid].add(n)){
                    return false;
                }
            }
        }

        return true;

    }
}
