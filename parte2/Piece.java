public enum Piece {
    WATER, CIRCLE, LEFT, RIGHT, TOP, BOTTOM, MIDDLE;

    public char toChar(){
        char character = 'X';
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
    public static Piece fromChar2( char c ){
        Piece piece = WATER;
        switch(c){
            case  'X': piece = WATER;   break;
            case 'C' : piece  = CIRCLE;  break;
            case 'L' : piece  = LEFT ;   break;
            case 'R' : piece  = LEFT;   break;
            case 'T' : piece  =  TOP ;    break;
            case 'B': piece  = BOTTOM ;  break;
            case 'M': piece  = MIDDLE;   break;
        } return piece;
    }
}

