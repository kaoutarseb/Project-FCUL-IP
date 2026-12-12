import java.util.Arrays;

/**
 * @author 67377 Gustavo Siqueira
 * @author 67410 Kaoutar Sebbagh
 * ShIPBattle
 */
public class ShIPBattle {
    private final int rows;
    private final int cols;
    private final int[] rowClues;
    private final int[] colClues;
    private final Piece[][] Board;
    private final Piece[][] solution;

    /**
     * Verifica se os argumentos definem um tabuleiro válido.
     *
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param cellsInitiallyFilled casas inicialmente preenchidas (numeradas
     *        a partir de 0, da esquerda para a direita, de cima para baixo)
     * @param initialPieces peça de cada casa de cellsInitiallyFilled
     * @param rowClues pistas das linhas
     * @param colClues pistas das colunas
     * @return true se 3 <= rows, cols <= 10, as casas são distintas e válidas,
     *         as peças não são nulas, as pistas são válidas (não negativas,
     *         com tamanho correto e soma 10) e o tabuleiro tem uma e uma só
     *         solução; false caso contrário
     */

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

    /**
     * Verifica se um vetor é não nulo e contém números distintos entre
     * 0 e rows * cols - 1.
     *
     * @param v vetor de casas a verificar
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @return true se o vetor é válido; false caso contrário
     */
    public static boolean DistintNumbers(int [] v, int rows, int cols){
        if (v == null)
            return false;
        for (int i = 0 ; i < v.length ; i++){
            if (v[i] < 0 || v[i] >= rows * cols)
                return false;
            for (int j = i + 1; j < v.length; j++) {
                if (v[i] == v[j]) {
                    return false;
                }
        }
        }return true;

    }

     /**
     * Verifica se nenhuma posição do vetor é null.
     *
     * @param initialPieces vetor de peças
     * @requires initialPieces != null
     * @return true se nenhuma peça é null; false caso contrário
     */
    public static boolean notNull( Piece[]initialPieces){
        for (int i = 0 ; i < initialPieces.length ; i++){
            if (initialPieces[i] == null)
                return false;
        }return true;

    }

     /**
     * Verifica se as pistas são válidas: vetores não nulos com o tamanho
     * certo, sem números negativos, e com soma 10 (total de peças de navio).
     *
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param rowClues pistas das linhas
     * @param colClues pistas das colunas
     * @return true se as pistas são válidas; false caso contrário
     */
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
  
     /**
     * Verifica se o tabuleiro definido pelos argumentos tem exatamente
     * uma solução.
     *
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param cellsInitiallyFilled casas inicialmente preenchidas
     * @param initialPieces peça de cada casa de cellsInitiallyFilled
     * @param rowClues pistas das linhas
     * @param colClues pistas das colunas
     * @requires os argumentos são consistentes entre si (casas válidas e
     *           distintas, tamanhos corretos)
     * @return true se o tabuleiro admite uma e uma só solução
     */
    static boolean hasOneSolution(int rows, int cols, int[] cellsInitiallyFilled, Piece[] initialPieces, int[] rowClues, int[] colClues){
        Piece [][] initialBoard = buildBoard(rows, cols, cellsInitiallyFilled, initialPieces);
        ShIPBattleSolver solver = new ShIPBattleSolver(rows, cols, initialBoard, rowClues, colClues);
        return solver.howManySolutions(2) == 1;
    }

    /**
     * Constrói a matriz do tabuleiro inicial a partir dos vetores de casas
     * e peças. As casas sem peça inicial ficam a null.
     *
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param cells casas inicialmente preenchidas
     * @param pieces peça de cada casa de cells
     * @requires cells e pieces têm o mesmo tamanho e as casas são válidas
     * @return matriz rows x cols com as peças iniciais
     */
    private static Piece[][] buildBoard(int rows, int cols, int[] cells, Piece[] pieces){
        Piece [][] Board = new Piece[rows][cols];
        for (int i = 0 ; i < cells.length ; i++ ){
            Board [ cells[i] / cols ][ cells[i] % cols] = pieces[i];
            
        }return Board;
    }

    /**
     * Constrói um tabuleiro com base nos argumentos dados.
     *
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param cellsInitiallyFilled casas inicialmente preenchidas
     * @param initialPieces peça de cada casa de cellsInitiallyFilled
     * @param rowClues pistas das linhas
     * @param colClues pistas das colunas
     * @requires definesBoard(rows, cols, cellsInitiallyFilled,
     *           initialPieces, rowClues, colClues)
     * @ensures o tabuleiro criado tem as peças iniciais, as pistas e a
     *          solução correspondentes
     */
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

    /**
     * Devolve o número de linhas da grelha.
     * @return número de linhas
     */
    public int rows() {
        return this.rows;
    }

    /**
     * Devolve o número de colunas da grelha.
     * @return número de colunas
     */
    public int columns(){
        return this.cols;
    }

    /**
     * Devolve a pista da linha dada.
     *
     * @param row linha 
     * @requires 1 <= row <= rows()
     * @return pista da linha
     */
    public int getRowClue(int row){
        return this.rowClues[row - 1];
    }

     /**
     * Devolve a pista da coluna dada.
     *
     * @param col coluna 
     * @requires 1 <= col <= columns()
     * @return pista da coluna
     */
    public int getColClue(int col){
        return this.colClues[col - 1];
    }

    /**
     * Indica se a casa dada tem uma peça inicialmente preenchida.
     *
     * @param row linha 
     * @param col coluna 
     * @requires 1 <= row <= rows() && 1 <= col <= columns()
     * @return true se a casa tem peça inicial; false caso contrário
     */
    public boolean hasInitialPiece(int row, int col){
        return Board[row - 1][col - 1] != null;
    }

     /**
     * Devolve a peça inicialmente preenchida na casa dada.
     *
     * @param row linha 
     * @param col coluna 
     * @requires 1 <= row <= rows() && 1 <= col <= columns()
     *           && hasInitialPiece(row, col)
     * @return peça inicial da casa
     */
    public Piece getInitialPiece(int row, int col){
        return Board[row - 1][col - 1];
    }

    /**
     * Devolve a peça que a solução do puzzle tem na casa dada.
     *
     * @param row linha 
     * @param col coluna 
     * @requires 1 <= row <= rows() && 1 <= col <= columns()
     * @return peça da solução nessa casa
     */
    public Piece getPieceOfSolution(int row, int col){

         return solution[row - 1][col - 1];
    }
    
    /**
     * Devolve a representação textual do tabuleiro inicial, com as pistas
     * de linha à direita e as pistas de coluna em baixo. As casas sem peça
     * são representadas por '.'.
     *
     * @return representação textual do tabuleiro
     */
    public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (Board[i][j] == null) {
                sb.append('.');
            } else {
                sb.append(Board[i][j].toChar());
            }
        }
        sb.append(' ').append(rowClues[i]).append('\n');
    }
    for (int j = 0; j < cols; j++) {
        sb.append(colClues[j]);
    }sb.append('\n');
    return sb.toString();

    }

    /**
     * Indica se este tabuleiro e other têm o mesmo tamanho, as mesmas
     * pistas de linha e de coluna e as mesmas peças no tabuleiro inicial.
     *
     * @param other outro tabuleiro
     * @requires other != null
     * @return true se os tabuleiros têm as mesmas peças e pistas;
     *         false caso contrário
     */
    public boolean samePieces(ShIPBattle other){
        if ( rows != other.rows || cols != other.cols){
            return false;
        }
        for (int i = 0 ; i < this.Board.length; i ++ ){
            if (!Arrays.equals(this.Board[i], other.Board[i] ))
                return false;
            
        }
        
        if ( !Arrays.equals(this.colClues, other.colClues)   || !Arrays.equals(this.rowClues, other.rowClues)  ){
            return false;
        }

        return true;
    }
    
}   
    
