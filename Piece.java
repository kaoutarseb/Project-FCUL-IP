public enum Piece {
    WATER, CIRCLE, LEFT, RIGHT, TOP, BOTTOM, MIDDLE;

    public char toChar(){
        char character = '.';
        switch(this){
            case WATER : character = 'X';   break;
            case CIRCLE : character = 'C';  break;
            case LEFT : character = 'L' ;   break;
            case RIGHT : character = 'R';   break;
            case TOP : character = 'T' ;    break;
            case BOTTOM: character = 'B' ;  break;
            case MIDDLE: character = 'M';   break;
        } return character;
    }

    public static Piece fromChar( char c ){
        for ( Piece p : Piece.values()){
            if (p.toChar() == c){
                return p;
            }
        }return WATER;
    }

    public boolean isShip(){
        if (this.ordinal() > 0)
            return true;
        else 
            return false;
    }
    
}

