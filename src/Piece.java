public enum Piece {
    BLACK,
    WHITE,
    EMPTY;

    public String getSymbol(){
        switch(this){
            case BLACK: return "○";
            case WHITE: return "●";
            default : return "×"; 
        }
    }
}
