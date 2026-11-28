class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map <Integer,List> rows = new HashMap<>();
        Map <Integer,List> columns = new HashMap<>();
        Map <Integer,List> grids = new HashMap<>();
        for (int i = 0; i < 9; i++){
            rows.put(i, new ArrayList<>());
            columns.put(i, new ArrayList<>());
            grids.put(i, new ArrayList<>());

        }
        for (int row = 0; row < 9; row++ ){
            for (int col = 0; col < 9; col++){
                if(board[row][col] != '.' ){
                    int num = board[row][col] - '0';
                    if (rows.get(row).contains(num)){
                        return false;
                    }
                    if (columns.get(col).contains(num)){
                        return false;
                    }
                    int grid = 0;
                    if (row < 3){
                        if (col < 3){
                            grid = 0;
                        }
                        else if (col < 6){
                            grid = 1;
                        }
                        else {
                            grid = 2;
                        }
                    }
                    else if (row < 6){
                        if (col < 3){
                            grid = 3;
                        }
                        else if (col < 6){
                            grid = 4;
                        }
                        else {
                            grid = 5;
                        }
                    }
                    else{
                        if (col < 3){
                            grid = 6;
                        }
                        else if (col < 6){
                            grid = 7;
                        }
                        else {
                            grid = 8;
                        }
                    }
                    if (grids.get(grid).contains(num)){
                        return false;
                    }
                    grids.get(grid).add(num);
                    rows.get(row).add(num);
                    columns.get(col).add(num);


                }
            }
        }
        return true;

    }
}
