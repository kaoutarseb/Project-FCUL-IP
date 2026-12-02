public class ShiPBattle {

    private Piece [][] board ;
    
    public static boolean definesBoard(int rows, int cols, int[] cellsInitiallyFilled, Piece[] initialPieces, int[] rowClues, int[] colClues){
        if ( rows < 3 || rows > 10 || cols < 3 || cols > 10){
            return false;
        }
        if (!numerosDistintos(cellsInitiallyFilled , rows, cols)){
            return false;
        }
        if (initialPieces.length != cellsInitiallyFilled.length || !validClues(rows, cols, rowClues, colClues) || !notNull(initialPieces) ){
            return false;
        }
        //TODO _VERIFICAR QUE ADMITE SÓ UMA SOLUÇAO

        return true;
    }

    public static boolean numerosDistintos(int [] v, int rows, int cols){
        if (v == null)
                return false;
        for (int i = 0 ; i < v.length ; i++){
            if (v[i] != i)
                return false;
        }return true;

    }

    public static boolean notNull( Piece[]initialPieces){
        for (int i = 0 ; i < initialPieces.length ; i++){
            if (initialPieces[i] == null)
                return false;
        }return true;

    }


    public static boolean validClues(int rows, int cols,  int[] rowClues, int[] colClues){
        if ( rowClues == null || rows != rowClues.length  ){
            return false;
        }
        if ( colClues == null || cols != colClues.length ){
            return false;
        }
        int countRowClues = 0;
        int countColClues = 0;
        for (int row = 0 ; row < rowClues.length; row ++){
            countRowClues += rowClues[i];
            if (rowClues[row] < 0)
                return false;
        }
        for (int col = 0 ; col < colClues.length; col ++){
            countColClues += colClues[i];
            if (rowClues[col] < 0)
                return false;
        }
        if (countRowClues != 10 || countColClues != 10)
            return false;

        return true;
    }

    public ShIPBattle(int rows, int cols, int[] cellsInitiallyFilled, Piece[]initialPieces, int[] rowClues, int[] colClues){

    }
}
