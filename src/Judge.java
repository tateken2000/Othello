public class Judge {
    public Result judgeResult(int blackPiece,int whitePiece ){
        if(blackPiece > whitePiece){
            return Result.BLACKWIN;
        }if(blackPiece < whitePiece){
            return Result.BLACKLOSE;
        }
        return Result.DRAW;
    }
}
