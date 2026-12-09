import java.util.Scanner;
import java.lang.Character;

public class ShiPBattleTxt {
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
        
        if (args.length == 2){
            int rows = Integer.parseInt(args[0]);
            int cols = Integer.parseInt(args[1]);
            ShIPBattleRandom rd = new  ShIPBattleRandom (rows, cols);
        do {
            ShIPBattle board = rd.nextBoard();
            play( board,reader);
            
        }while (rd.hasNextBoard());
        System.out.println("Não existe mais nenhum tabuleiro de tamanho 4 x 6 para jogar.");  
    }
        reader.close();
    }
    
    public static void play(ShIPBattle board,Scanner reader){
        int play = 0;
        boolean valid;
        int rows= board.rows();
        int cols = board.columns();
        int hints = (int) Math.sqrt( board.rows()* board.columns());
        ShIPBattleGame game = new ShIPBattleGame(board, hints);
        System.out.println("As pistas do tabuleiro:");
        board.toString();
        System.out.println("Tens disponíveis " + hints +" dicas. Boa sorte!");
        do{
            printMenu();
            do {
                System.out.println("Jogada?");
            if (reader.hasNextInt())
                play = reader.nextInt();
            valid = play < 11 && play >= 0;
            if( valid)
                playMove(reader, play, game);
            else 
                System.out.print("Jogada inválida, tenta novamente"); 
            }while( !valid);
            System.out.println("------------------");
            System.out.println("Estado do jogo:");
            game.toString();
            System.out.println("------------------");
            board.toString();
            System.out.println("------------------");

        }while(game.isOver());
        System.out.println("Parabéns, resolveste o tabuleiro!");
    }

    public static void playMove(Scanner reader, int play, ShIPBattleGame game){
        int row = 0;
        int col = 0;
        switch (play){
            case 0:
                game.fill(getRow(reader), getCol(reader), Piece.WATER);
                break;
            case 1:
                game.fill(getRow(reader), getCol(reader), Piece.CIRCLE);
                break;
            case 2 :
                game.fill(getRow(reader), getCol(reader), Piece.LEFT);
                break;
            case 3 :
                game.fill(getRow(reader), getCol(reader), Piece.RIGHT);
                break;
            case 4 :
                game.fill(getRow(reader), getCol(reader), Piece.TOP);
                break;
            case 5 :
                game.fill(getRow(reader), getCol(reader), Piece.BOTTOM);
                break;
            case 6:
                game.fill(getRow(reader), getCol(reader), Piece.MIDDLE);
                break;
            case 7:
                game.unfill(getRow(reader), getCol(reader));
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
                game.checkIfCorrectUsingHint();
                break;
        }
    }
    
    public static int getRow(Scanner reader){
        int row = 0;
            System.out.print("Linha (começa em 1)?");
            if (reader.hasNextInt())
                row = reader.nextInt();
        return row;
    }
    public static int getCol(Scanner reader){
        int col = 0;
            System.out.print("Coluna (começa em 1)?");
            if (reader.hasNextInt())
                col = reader.nextInt();
        return col;
    }

    public static void printMenu(){
        System.out.println("Tens disponíveis 4 dicas. Boa sorte!");
        for (int i = 0 ; i< OPTIONS.length; i++){
            System.out.println(i + " - " + OPTIONS[i]);
        }
    } 
}

