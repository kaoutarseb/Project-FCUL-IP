import java.util.Scanner;

/**
 * @author 67377 Gustavo Siqueira
 * @author 67410 Kaoutar Sebbagh
 * 
 * Interface textual do jogo ShIPBattle: permite a um jogador resolver um
 * ou mais tabuleiros de uma dada dimensão.
 */

public class ShIPBattleTxt {
    private static final String[] OPTIONS ={
        "Preencher com água (X)",
        "Preencher com peça de navio - Círculo (C)",
        "Preencher com peça de navio - Esquerda/Left (L)",
        "Preencher com peça de navio - Direita/Right (R)",
        " Preencher com peça de navio - Topo/Top (T) ",
        "Preencher com peça de navio - Baixo/Bottom (B)",
        "Preencher com peça de navio - Meio/Middle (M)",
        "Limpar",
        "Preencher linha com água (X)",
        "Preencher coluna com água (X)",
        "Preencher restantes com água (X)",
        "Verificar se as casas já preenchidas estão bem, com dica"
    };
    private static final Piece[] PIECES = {
        Piece.WATER, Piece.CIRCLE, Piece.LEFT, Piece.RIGHT,
        Piece.TOP, Piece.BOTTOM, Piece.MIDDLE
    };

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        boolean stillPlay = true;
        
        
            int rows = Integer.parseInt(args[0]);
            int cols = Integer.parseInt(args[1]);
            ShIPBattleRandom rd = new  ShIPBattleRandom (rows, cols);
    
            if (!rd.hasNextBoard()){
                System.out.println("Não existe mais nenhum tabuleiro de tamanho " + rows + " x "+ cols+" para jogar."); 
            }
            else{
                while(rd.hasNextBoard() && stillPlay){
                
                    ShIPBattle board = rd.nextBoard();
                    play( board , reader); 
                    if (rd.hasNextBoard()){
                        System.out.print("Queres tentar resolver um novo tabuleiro (true/false) ");
                        stillPlay = reader.nextBoolean();
                    }else{
                        System.out.println("Não existe mais nenhum tabuleiro de tamanho " + rows + " x "+ cols+" para jogar."); 
                        stillPlay = false;
                    }
                }
                System.out.println("Espero que tenhas gostado. Volta sempre!");
            }
        
        reader.close();
    }

    /**
     * Joga o tabuleiro dado, interagindo com o jogador através do reader,
     * até o tabuleiro estar resolvido.
     *
     * @param board tabuleiro a resolver
     * @param reader leitor de onde são lidas as jogadas
     * @requires board != null && reader != null
     */
    public static void play(ShIPBattle board,Scanner reader){
        int row, col;
        int pos, play;
        int rows= board.rows();
        int cols = board.columns();
        int hints = numberOfHints(board.rows()* board.columns());
        ShIPBattleGame game = new ShIPBattleGame(board, hints);

        System.out.println("As pistas do tabuleiro:");
        System.out.print(board.toString());
        System.out.println("Tens disponíveis " + hints +" dicas. Boa sorte!");
        do{
            printMenu();
                System.out.print("Jogada? "); 
            do{ 
                if (reader.hasNextInt())
                    play = reader.nextInt();
                else {
                    reader.next();
                    play = -1;
                }
                if (play >  11 || play < 0 ) 
                    System.out.print("Jogada inválida, tenta novamente : "); 
            }while( play >  11 || play < 0 );
            
            if (play >= 7 && play <= 11){
                playMove2(reader, play,game, hints, rows, cols);
            } else if ( play < 7){
                pos = getCase(reader,rows ,cols, game);
                playMove1(reader,play, game, rowOfPosition(pos, cols), colOfPosition( pos,cols));
            }
            System.out.println("------------------");
            System.out.println("Estado do jogo:");
            System.out.println(game.toString());
            System.out.println("------------------");
            System.out.print(board.toString());
            System.out.println("------------------");
        }while( !game.isOver());
        System.out.println("Parabéns, resolveste o tabuleiro");
    }

     /**
     * Executa as jogadas que preenchem uma casa com uma peça (opções 0 a 6
     * do menu).
     *
     * @param play opção do menu escolhida
     * @param game jogo em curso
     * @param row linha da casa (a partir de 1)
     * @param col coluna da casa (a partir de 1)
     * @requires 0 <= play <= 6 && 1 <= row <= game.rows()
     *           && 1 <= col <= game.columns()
     *           && !game.hasInitialPiece(row, col) && !game.isOver()
     * @ensures a casa (row, col) fica preenchida com a peça da opção
     */
    public static void playMove1(Scanner reader, int play, ShIPBattleGame game, int row, int col ){
        switch (play){
            case 0:
            case 1:
            case 2 :
            case 3 :
            case 4 :
            case 5 :
            case 6:
                game.fill(row, col, PIECES[play]);
                break;
        }
    }

    /**
     * Executa as restantes jogadas do menu (opções 7 a 11): limpar uma casa,
     * encher linha, coluna ou restantes com água, e pedir uma dica.
     *
     * @param reader leitor de onde são lidos os dados da jogada
     * @param play opção do menu escolhida
     * @param game jogo em curso
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @requires 7 <= play <= 11 && !game.isOver()
     */
    public static void playMove2(Scanner reader, int play, ShIPBattleGame game, int hints, int rows, int cols){
        int row,col;
        switch (play){
            case 7:
                row = getRow(reader, rows);
                col = getCol(reader, cols);
                if (game.hasInitialPiece(row, col))
                    System.out.println("Não pode limpar uma peça inicial.");
                else
                    game.unfill(row,col);
                break;
            case 8 :
                game.fillRowWithWater(getRow(reader, rows));
                break;
            case 9:
                game.fillColWithWater(getCol(reader, cols));
                break;
            case 10:
                game.fillRemainingWithWater();
                break;
            case 11 :
                if (game.getAvailableHints() > 0)
                    if (game.checkIfCorrectUsingHint()){
                        System.out.println("Todas as casas preenchidas estão bem");
                    }else{
                        System.out.println("As casas preenchidas não estão bem");
                    }
                else{
                    System.out.println("Já não tem mais dicas ");
                }
                break;
        }
    }

     /**
     * Pede ao jogador uma linha, repetindo o pedido até ser válida.
     *
     * @param reader leitor de onde a linha é lida
     * @param rows número de linhas da grelha
     * @requires rows > 0
     * @return linha escolhida, com 1 <= linha <= rows
     */
    public static int getRow(Scanner reader, int rows) {
        int row;
        do {
            System.out.print("Linha (começa em 1)? ");
            if (reader.hasNextInt()) {
                row = reader.nextInt();
            } else {
                reader.next();
                row = -1;
            }
            if (row < 1 || row > rows) {
                System.out.println("Linha inválida.");
            }
        } while (row < 1 || row > rows);
        return row;
    }

    /**
     * Pede ao jogador uma coluna, repetindo o pedido até ser válida.
     *
     * @param reader leitor de onde a coluna é lida
     * @param cols número de colunas da grelha
     * @requires cols > 0
     * @return coluna escolhida, com 1 <= coluna <= cols
     */
    public static int getCol(Scanner reader, int cols){
        int col = 0;
        do{
            System.out.print("Coluna (começa em 1)? ");
            if (reader.hasNextInt()){
                col = reader.nextInt();
            }else {
                reader.next();
                col = -1;
            }if (col < 1 || col > cols) {
                System.out.println("Coluna inválida.");
            }
        } while (col < 1 || col > cols);
    
        return col;
    }

    /**
     * Devolve a linha (a partir de 1) de uma posição da grelha.
     *
     * @param pos posição da casa, numerada a partir de 0
     * @param cols número de colunas da grelha
     * @requires pos >= 0 && cols > 0
     * @return linha da casa
     */
    public static int rowOfPosition(int pos, int cols){
        return  (pos / cols) +1;
    }

    /**
     * Devolve a coluna (a partir de 1) de uma posição da grelha.
     *
     * @param pos posição da casa, numerada a partir de 0
     * @param cols número de colunas da grelha
     * @requires pos >= 0 && cols > 0
     * @return coluna da casa
     */
    public static int colOfPosition(int pos, int cols){
        return (pos % cols) +1;
    }

    /**
     * Imprime o menu com as opções de jogo.
     */
    public static void printMenu(){
        for (int i = 0 ; i< OPTIONS.length; i++){
            System.out.println(i + " - " + OPTIONS[i]);
        }
    } 
    
    /**
     * Calcula o número de dicas: o maior inteiro menor que a raiz quadrada
     * de n.
     *
     * @param n número de casas da grelha
     * @requires n > 0
     * @return o maior inteiro estritamente menor que a raiz quadrada de n
     */
    private static int numberOfHints(int n){
        int hints = (int) Math.sqrt(n);
        if ( hints * hints == n){
            hints --;
        }return hints;
    }

    /**
     * Pede ao jogador uma casa (numerada a partir de 0) que não seja uma
     * peça inicial, repetindo o pedido até ser válida.
     *
     * @param reader leitor de onde a casa é lida
     * @param rows número de linhas da grelha
     * @param cols número de colunas da grelha
     * @param game jogo em curso
     * @requires rows > 0 && cols > 0
     * @return posição da casa, com 0 <= posição < rows * cols, que não tem
     *         peça inicial
     */
    public static int getCase (Scanner reader, int rows , int cols, ShIPBattleGame game){
        int row,col,pos;
        boolean valid;
        do{
            System.out.print("Casa (0-index)? "); 
            if (reader.hasNextInt())
                pos = reader.nextInt();
            else {
                reader.next();
                pos = -1;
            }
            valid = pos >= 0 && pos< rows * cols;
            if (!valid){
                System.out.println("Casa inválida.");
            } else if (game.hasInitialPiece(rowOfPosition( pos,cols), colOfPosition( pos,cols)) ){
                System.out.println("Essa casa já tem uma peça inicial.");
                valid = false;
            }
        } while(!valid ) ;
        return pos;
    }
}

