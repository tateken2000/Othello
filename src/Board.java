public class Board {
    
    private static final int size = 8;
    private Piece [][] board = new Piece [size][size];

    public Board(){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                board[i][j] = Piece.EMPTY;
            }
        }
        setupBoard();
    }

    private void setupBoard(){
        board[3][3] = Piece.WHITE;
        board[4][4] = Piece.WHITE;
        board[4][3] = Piece.BLACK;
        board[3][4] = Piece.BLACK;
    }

    public void printBoard(){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                System.out.print(board[i][j].getSymbol());
            }
            System.out.println();
        }
    }
}
