public class Board {
    
    private static final int size = 8;
    private Piece [][] board = new Piece [size][size];

    // 初期盤面生成
    public Board(){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                board[i][j] = Piece.EMPTY;
            }
        }
        setupBoard();
    }

    // 初期配置
    private void setupBoard(){
        board[3][3] = Piece.WHITE;
        board[4][4] = Piece.WHITE;
        board[4][3] = Piece.BLACK;
        board[3][4] = Piece.BLACK;
    }

    // 盤面出力
    public void printBoard(Piece currentPiece){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(board[i][j] == Piece.EMPTY && canPlace(i, j, currentPiece)){
                     System.out.print("△");
                }else{
                     System.out.print(board[i][j].getSymbol());
                }
            }
            System.out.println();
        }
    }

    // 駒カウント
    public int countPiece(Piece piece){
        int count = 0;
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(board[i][j] == piece){
                    count++;
                }
            }
        }
        return count;
    }

    // 置ける場所判定
    public boolean canPlace(int x,int y,Piece piece){
        Piece oppnentPiece = piece.getOppentPiece();

        if(board[x][y] != Piece.EMPTY){
            return false;
        }

        // 8方向ループ
        for(int dx = -1 ; dx <= 1; dx++){
            for(int dy = -1 ; dy <= 1; dy++){
                if(dx == 0 && dy == 0){
                    continue;
                }
                // 範囲内であることと相手の駒であることの判定
                if(x + dx < 0  || x + dx >= size ||
                    y + dy < 0 || y + dy >= size ||
                     board[x + dx][y + dy] != oppnentPiece){
                    continue;
                }
                int i = 1;
                // 相手の駒が続くまでの判定
                while(x + dx*i >= 0  && x + dx*i < size &&
                       y + dy*i >= 0 && y + dy*i < size &&
                       board[x + dx*i][y + dy*i] == oppnentPiece){
                    i++;
                }
                if(x + dx*i >= 0 && x + dx*i < size &&
                     y + dy*i >= 0 && y + dy*i < size &&
                    board[x + dx*i][y + dy*i] == piece){
                    return true;
                }
            }
        }
        return false;
    }

    //  駒の配置
    public void placePiece(int row , int Line , Piece currentPiece){
        board[row][Line] = currentPiece;
        Piece oppnentPiece = currentPiece.getOppentPiece();
        // 8方向ループ
        for(int dx = -1 ; dx <= 1; dx++){
            for(int dy = -1 ; dy <= 1; dy++){
                    if(dx == 0 && dy == 0){
                        continue;
                    }
                // 範囲内であることと相手の駒であることの判定
                if(row + dx < 0  || row + dx >= size ||
                    Line + dy < 0 || Line + dy >= size ||
                     board[row + dx][Line + dy] != oppnentPiece){
                    continue;
                }
                int i = 1;
                // 相手の駒が続くまでの判定
                while(row + dx*i >= 0  && row + dx*i < size &&
                       Line + dy*i >= 0 && Line + dy*i < size &&
                       board[row + dx*i][Line + dy*i] == oppnentPiece){
                    i++;
                }
                if(row + dx*i >= 0 && row + dx*i < size &&
                     Line + dy*i >= 0 && Line + dy*i < size &&
                    board[row + dx*i][Line + dy*i] == currentPiece){
                    //反転処理
                    for(int j = 1; j < i; j++){
                        board[row + dx*j][Line + dy*j] = currentPiece;
                    }
                }
            }
        }
    }
    // 空場所判定
    public boolean boardEmpty(){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(board[i][j] == Piece.EMPTY){
                    return true;
                }               
            }
        }
        return false;
    }

    // 置ける場所判定
    public boolean hasPlace(Piece piece){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(canPlace(i, j, piece)){
                    return true;
                }
            }
        }
        return false;
    }
}
