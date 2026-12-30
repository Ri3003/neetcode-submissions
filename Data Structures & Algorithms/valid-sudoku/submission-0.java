class Solution {
    public boolean isValidSudoku(char[][] board) {
       List<Set<Character>> rows = new ArrayList<>();

List<Set<Character>> cols = new ArrayList<>();
List<Set<Character>> boxes = new ArrayList<>(); 

//initialize the board n hashset 
for(int i = 0 ; i < 9; i++){
    rows.add(new HashSet<Character>());
    cols.add(new HashSet<Character>());
    boxes.add(new HashSet<Character>());
}
       for(int i = 0; i < 9 ; i++){

        for(int j = 0; j<9 ;j++){

            char ch = board[i][j];
            if (ch == '.') {
                continue;
            }
            int boxIndex = ((i/3)*3) + (j/3);
                if (!rows.get(i).add(ch) ||
                    !cols.get(j).add(ch) ||
                    !boxes.get(boxIndex).add(ch)) 
                    {
                        return false;
                    }
            }

        }
        return true;
    }
}
