public enum Piece {
    BLACK,
    WHITE,
    EMPTY;

    public String getSymbol(){
        switch(this){
            case BLACK: return "●";
            case WHITE: return "○";
            default : return "×"; 
        }
    }

    public Piece getOppentPiece(){
        if(this == BLACK){
            return WHITE;
        }
        else if (this == WHITE){
            return BLACK;
        }else {
            return EMPTY;
        }
    }
        
    public Piece turnGame(){
        return this == Piece.BLACK ? Piece.WHITE :Piece.BLACK;
    }
}
