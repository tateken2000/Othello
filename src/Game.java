import java.util.Scanner;

public class Game {
    
    private Scanner scanner = new Scanner(System.in);
    public void start(){

        Piece currentPiece = Piece.BLACK;

        Board board = new Board();

        int blackPiece = board.countPiece(Piece.BLACK);;
        int whitePiece = board.countPiece(Piece.WHITE);;

        while(board.boardEmpty()){
            // スキップ処理
            if(!board.hasPlace(currentPiece)){
                if(!board.hasPlace(currentPiece.turnGame())){
                    break;
                }
                currentPiece = currentPiece.turnGame();
                continue;
            }
            System.out.println("現在のターン：" + currentPiece);
            blackPiece = board.countPiece(Piece.BLACK);
            whitePiece = board.countPiece(Piece.WHITE);
            System.out.println("黒の枚数:" + blackPiece);
            System.out.println("白の枚数:" + whitePiece);         
            board.printBoard(currentPiece);
            int row = scanner.nextInt();
            int Line = scanner.nextInt();
            boolean flag = board.canPlace(row, Line, currentPiece);
            while(!flag){
                System.out.println("置き場所が正しくないのでもう一度入力してください");
                row = scanner.nextInt();
                Line = scanner.nextInt();
                flag = board.canPlace(row, Line, currentPiece);
            }
            board.placePiece(row, Line, currentPiece);      
            currentPiece = currentPiece.turnGame();
        }

        // 勝敗判定
        Judge judge = new Judge();
        System.out.println("勝敗判定");
        System.out.println(judge.judgeResult(blackPiece, whitePiece));

    }
}
