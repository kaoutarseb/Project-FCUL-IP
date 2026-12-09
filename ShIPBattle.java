import java.util.Arrays;

public class ShIPBattle {
    private final int rows;
    private final int cols;
    private final int[] rowClues;
    private final int[] colClues;
    private final Piece[][] Board;
    private final Piece[][] solution;

    public static boolean definesBoard(int rows, int cols, int[] cellsInitiallyFilled, Piece[] initialPieces, int[] rowClues, int[] colClues){
        if ( rows < 3 || rows > 10 || cols < 3 || cols > 10){
            return false;
        }
        if (!DistintNumbers(cellsInitiallyFilled , rows, cols)){
            return false;
        }
        if (initialPieces == null) {
            return false;
        }
        if (initialPieces.length != cellsInitiallyFilled.length || !validClues(rows, cols, rowClues, colClues) || !notNull(initialPieces) ){
            return false;
        }
        if (!hasOneSolution(rows, cols, cellsInitiallyFilled, initialPieces, rowClues, colClues)){
            return false;
        }
        return true;
    }

    public static boolean DistintNumbers(int [] v, int rows, int cols){
        if (v == null)
            return false;
        for (int i = 0 ; i < v.length ; i++){
            if (v[i] < 0 || v[i] > rows * cols)
                return false;
            for (int j = i + 1; j < v.length; j++) {
            if (v[i] == v[j]) {
                return false;
            }
        }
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
            countRowClues += rowClues[row];
            if (rowClues[row] < 0)
                return false;
        }
        for (int col = 0 ; col < colClues.length; col ++){
            countColClues += colClues[col];
            if (colClues[col] < 0)
                return false;
        }
        if (countRowClues != 10 || countColClues != 10)
            return false;

        return true;
    }
  
    static boolean hasOneSolution(int rows, int cols, int[] cellsInitiallyFilled, Piece[] initialPieces, int[] rowClues, int[] colClues){
        Piece [][] initialBoard = buildBoard(rows, cols, cellsInitiallyFilled, initialPieces);
        ShIPBattleSolver solver = new ShIPBattleSolver(rows, cols, initialBoard, rowClues, colClues);
        return solver.howManySolutions(2) == 1;
    }

    private static Piece[][] buildBoard(int rows, int cols, int[] cells, Piece[] pieces){
        Piece [][] Board = new Piece[rows][cols];
        for (int i = 0 ; i < cells.length ; i++ ){
            Board [ cells[i] / cols ][ cells[i] % cols] = pieces[i];
            
        }return Board;
    }

    public ShIPBattle(int rows, int cols, int[] cellsInitiallyFilled, Piece[] initialPieces, int[] rowClues, int[] colClues){
        this.rows = rows;
        this.cols = cols;
        this.Board =  buildBoard(rows,cols, cellsInitiallyFilled, initialPieces);
        this.rowClues = new int [rows];
        for (int i = 0 ; i < rows; i++)
            this.rowClues [i] = rowClues [i];
        this.colClues = new int [cols];
        for (int i = 0 ; i < cols; i++)
            this.colClues [i] = colClues [i];
        ShIPBattleSolver solver = new ShIPBattleSolver(rows, cols, this.Board, this.rowClues, this.colClues);
        this.solution = solver.findSolutions(1)[0];
    }

    public int rows() {
        return this.rows;
    }

    public int columns(){
        return this.cols;
    }

    public int getRowClue(int row){
        return this.rowClues[row - 1];
    }

    public int getColClue(int col){
        return this.colClues[col - 1];
    }

    public boolean hasInitialPiece(int row, int col){
        return Board[row - 1][col - 1] != null;
    }

    public Piece getInitialPiece(int row, int col){
        return Board[row - 1][col - 1];
    }

    public Piece getPieceOfSolution(int row, int col){

         return solution[row - 1][col - 1];
    }
    
    public String toString(){
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for( int row = 0 ; row < this.rows; row ++){
            for (int col = 0 ; col < this.cols ; col++){
                if (this.Board[row][col] == null){
                    sb.append('.');
                    count++;
                }    
                else{ 
                    sb.append(this.Board[row][col].toChar());
                    count ++;
                }
                if (count == this.rows){
                    sb.append(' '+ this.rowClues[row] );
                    sb.append("\n");
                }
            }
        }
        for (int col = 0 ; col < this.cols ; col++){
            sb.append(colClues[col]);
        }return sb.toString();
    }

    public String toString2(){
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for( int i = 0 ; i < this.rows;  i ++){
            if (this.Board[i / this.cols][i % this.cols] == null){
                    sb.append('.');
                    
                }    
            else{ 
                sb.append(this.Board[row][col].toChar());
                
        }
        for (int col = 0 ; col < this.cols ; col++){
            sb.append(colClues[col]);
        }return sb.toString();
    }



    
    public boolean samePieces(ShIPBattle other){
        if (other.Board.length != this.Board.length ){
            return false;
        }
        for (int i = 0 ; i < this.Board.length; i ++ ){
                if (other.Board[i].length != this.Board[i].length || Arrays.equals(this.Board[i], (other.Board[i]) ))
                    return false;
            
        }
        
        if ( !Arrays.equals(this.colClues, other.colClues)   || !Arrays.equals(this.rowClues, other.rowClues)  ){
            return false;
        }

        return true;
    }
    /*
     if( this.colClues != other.colClues || this.rowClues != other.rowClues ){
     for (int i = 0 ; i < this.Board.length; i ++ ){
            for ( int j = 0 ; j < this.Board[i].length ; j++){
                if (other.Board[i].length != this.Board[i].length || other.Board[i][j] != this.Board[i][j] )
                    return false;
            }
        }
      */
}   
    
