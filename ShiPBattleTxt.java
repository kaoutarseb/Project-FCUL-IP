import java.util.Scanner;
import java.lang.Character;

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
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        boolean stillPlay = false;
        
        if (args.length == 2){
            int rows = Integer.parseInt(args[0]);
            int cols = Integer.parseInt(args[1]);
            ShIPBattleRandom rd = new  ShIPBattleRandom (rows, cols);
            if (!rd.hasNextBoard()){
                System.out.println("Não existe mais nenhum tabuleiro de tamanho " + rows + " x "+ cols+" para jogar."); 
            }
            else{
                do {
                ShIPBattle board = rd.nextBoard();
                play( board , reader); 
                System.out.print("Queres tentar resolver um novo tabuleiro (true/false) ");
                stillPlay = reader.nextBoolean();
                }while( stillPlay);
                
                System.out.println("Espero que tenhas gostado. Volta sempre!");
            }
        }
        reader.close();
    }
    
    public static void play(ShIPBattle board,Scanner reader){
        int row, col;
        int pos = 0;
        int play = 0;
        boolean valid ;
        int rows= board.rows();
        int cols = board.columns();
        int hints = (int) Math.sqrt( board.rows()* board.columns());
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
            
            if (play > 7 && play <= 11){
                playMove2(reader, play,game, hints);
            }else if  (play == 7){
                if (hints < 0){
                    System.out.println("Já não tem mais dicas ");
                } else{
                    playMove2(reader, play,game, hints);
                    hints --;
                    }
            } else if ( play < 7){
                do{
                    System.out.print("Casa (0-index)? "); 
                    if (reader.hasNextInt())
                        pos = reader.nextInt();
                    else {
                        reader.next();
                        pos = -1;
                    }
                    row = rowOfPosition( pos,cols);
                    col = colOfPosition( pos,cols);
                    valid = row > 0 && row <= rows && col > 0 && col <= cols;
                    if (!valid){
                        System.out.println("Casa inválida.");
                    } else if (game.hasInitialPiece(row, col) ){
                        System.out.println("Essa casa já tem uma peça inicial.");
                    }
                } while(!valid || game.hasInitialPiece(row, col)) ;
                playMove1(reader,play,  game,row,col);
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

    public static void playMove1(Scanner reader, int play, ShIPBattleGame game, int row, int col ){
        switch (play){
            case 0:
                game.fill(row, col, Piece.WATER);
                break;
            case 1:
                game.fill(row, col, Piece.CIRCLE);
                break;
            case 2 :
                game.fill(row, col, Piece.LEFT);
                break;
            case 3 :
                game.fill(row, col, Piece.RIGHT);
                break;
            case 4 :
                game.fill(row, col, Piece.TOP);
                break;
            case 5 :
                game.fill(row, col, Piece.BOTTOM);
                break;
            case 6:
                game.fill(row, col, Piece.MIDDLE);
                break;
        }
    }
    public static void playMove2(Scanner reader, int play, ShIPBattleGame game, int hints){
        int row,col;
        switch (play){
            case 7:
                row = getRow(reader);
                col = getCol(reader);
                if (game.hasInitialPiece(row, col))
                    System.out.println("Não pode limpar uma peça inicial.");
                else
                    game.unfill(row,col);
                break;
            case 8 :
                game.fillRowWithWater(getRow(reader));
                break;
            case 9:
                game.fillColWithWater(getCol(reader));
                break;
            case 10:
                game.fillRemainingWithWater();
                break;
            case 11 :
                if (game.checkIfCorrectUsingHint()){
                    System.out.println("Todas as casas preenchidas estão bem");
                }else{
                    System.out.println("As casas preenchidas não estão bem");
                }
                
                break;
        }
    }
    public static int getRow(Scanner reader){
        int row = 0;
            System.out.print("Linha (começa em 1)? ");
            if (reader.hasNextInt())
                row = reader.nextInt();
        return row;
    }
    public static int getCol(Scanner reader){
        int col = 0;
            System.out.print("Coluna (começa em 1)? ");
            if (reader.hasNextInt())
                col = reader.nextInt();
    
        return col;
    }
    public static int getPos(Scanner reader){
        int pos = 0;
        System.out.print("Casa (0-index)? ");
        if (reader.hasNextInt())
            pos = reader.nextInt();

  
        return pos;
    }

    public static int rowOfPosition(int pos, int cols){
        return  (pos / cols) +1;
    }

    public static int colOfPosition(int pos, int cols){
        return (pos % cols) +1;
    }

    public static void printMenu(){
        for (int i = 0 ; i< OPTIONS.length; i++){
            System.out.println(i + " - " + OPTIONS[i]);
        }
    } 
    

}

