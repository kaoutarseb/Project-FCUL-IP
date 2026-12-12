import java.util.Random;

/**
 * @author 67377 Gustavo Siqueira
 * @author 67410 Kaoutar Sebbagh
 * Gerador aleatório de tabuleiros pré-definidos para o jogo ShIPBattle,
 * garantindo que nenhum tabuleiro é repetido dentro da mesma dimensão.
 */
public class ShIPBattleRandom {

	private Random rdom = new Random();
	private final int rows;
	private final int cols;

	private final String board4x5_1 = 
					"..L..4"
                  + ".....1"
                  + "...X.3"
                  + "....B2"
                  + "40213";

	private final String board4x5_2 = 
					"T..X.3"
                  + ".....3"
                  + ".X...2"
                  + "C..X.2"
                  + "30304";

	private final String board4x5_3 = 
					"....T4"
                  + ".....1"
                  + ".X...3"
                  + "...X.2"
                  + "21304";
	
	private String[] boards4x5 = {board4x5_1, board4x5_2, board4x5_3};

	private final String board5x4_1 = 
					"L..R4"
                  + "....0"
                  + "...T2"
                  + ".X.M1"
                  + "L...3"
                  + "2314";

	private final String board5x4_2 = 
					"....4"
                  + "....0"
                  + ".M..3"
                  + "....0"
                  + "....3"
                  + "3322";

	private final String board5x4_3 = 
					"....2"
                  + "....1"
                  + "..X.3"
                  + "....0"
                  + ".M..4"
                  + "2314";
	
	private String[] boards5x4 = {board5x4_1, board5x4_2, board5x4_3};
	

	private String board6x6_1 = 
					"..X...4"
                  + "......0"
                  + "......4"
                  + "......0"
                  + "......1"
                  + "......1"
                  + "311221";

	private String board7x3_1 = 
					"T..1"
                  + "..X1"
                  + "...1"
                  + "...1"
                  + "..T2"
                  + "MX.2"
                  + "...2"
                  + "604";

	private String board3x7_1 = 
					".......6"
                  + ".......0"
                  + ".......4"
                  + "2221111";

	/**
	 * Remove um tabuleiro específico de um vetor de tabuleiros, devolvendo um novo
	 * vetor com menos um elemento ou {@code null} caso não restem tabuleiros.
	 *
	 * @param boards vetor original de representações textuais de tabuleiros
	 * @param board representação textual do tabuleiro a remover
	 * @return novo vetor sem o tabuleiro indicado, ou {@code null} se o vetor ficar vazio
	 */
	public static String[] removeBoard(String[] boards, String board)
	{
		if (boards.length == 1)
			return null;
		String[] restboards = new String[boards.length - 1];
		int j = 0;
	
		for (int i = 0; i < boards.length; i++)
		{
			if (!board.equals(boards[i]))
				restboards[j++] = boards[i];
		}
		return restboards;
	}
	
	/**
	 * Seleciona e remove aleatoriamente a representação textual de um tabuleiro
	 * disponível com as dimensões especificadas.
	 *
	 * @param rows número de linhas do tabuleiro
	 * @param cols número de colunas do tabuleiro
	 * @return representação textual do tabuleiro sorteado, ou {@code null} se não houver disponíveis
	 */
	public String randomBoard(int rows, int cols)
	{
		String board;
	
		if (rows == 5 && cols == 4)
		{
			board = this.boards5x4[rdom.nextInt(boards5x4.length)];
			this.boards5x4 = removeBoard(boards5x4, board);
			return (board);
		}
		if (rows == 4 && cols == 5)
		{
			board = this.boards4x5[rdom.nextInt(boards4x5.length)];
			this.boards4x5 = removeBoard(boards4x5, board);
			return (board);
		}
		if (rows == 7 && cols == 3)
		{
			board = this.board7x3_1;
			this.board7x3_1 = null;
			return (board);
		}
		if (rows == 3 && cols == 7)
		{
			board = this.board3x7_1;
			this.board3x7_1 = null;
			return (board);
		}
		return this.board6x6_1;
	}

	/**
	 * Extrai os índices lineares (de {@code 0} a {@code rows * cols - 1}) das casas
	 * inicialmente preenchidas a partir da representação textual do tabuleiro.
	 *
	 * @param board representação textual compacta do tabuleiro
	 * @param rows número de linhas do tabuleiro
	 * @param cols número de colunas do tabuleiro
	 * @return vetor com as posições das casas inicialmente preenchidas
	 */
	public static int[] parsingCells(String board, int rows, int cols)
	{
		int count = 0;
	
		for (int i = 0; i < board.length(); i++)
			count += (board.charAt(i) != '.' && !Character.isDigit(board.charAt(i))) ? 1 : 0;

		int[] cellsInitiallyFilled = new int[count];
		int j = 0;
		int position = 0;
		for (int i = 0; i < board.length(); i++)
		{
			if (board.charAt(i) != '.' && !Character.isDigit(board.charAt(i)))
				cellsInitiallyFilled[j++] = position;
			if (!Character.isDigit(board.charAt(i)))
				position++;
		}
		return cellsInitiallyFilled;
	}

	/**
	 * Extrai as peças iniciais presentes no tabuleiro pela ordem em que aparecem
	 * na sua representação textual.
	 *
	 * @param board representação textual compacta do tabuleiro
	 * @param rows número de linhas do tabuleiro
	 * @param cols número de colunas do tabuleiro
	 * @return vetor com as peças correspondentes às casas inicialmente preenchidas
	 */
	public static Piece[] parsingPieces(String board, int rows, int cols)
	{
		int count = 0;
	
		for (int i = 0; i < board.length(); i++)
			count += (board.charAt(i) != '.' && !Character.isDigit(board.charAt(i))) ? 1 : 0;

		Piece[] inPieces = new Piece[count];
		int j = 0;
		for (int i = 0; i < board.length(); i++)
		{
			if (board.charAt(i) != '.' && !Character.isDigit(board.charAt(i)))
				inPieces[j++] = Piece.fromChar(board.charAt(i));
		}
		return inPieces;
	}

	/**
	 * Extrai as pistas numéricas de cada coluna a partir da representação textual
	 * do tabuleiro.
	 *
	 * @param board representação textual compacta do tabuleiro
	 * @param rows número de linhas do tabuleiro
	 * @param cols número de colunas do tabuleiro
	 * @return vetor com o número de segmentos de navio por coluna
	 */
	public static int[] parsingCol(String board, int rows, int cols)
	{
		int[] colClues = new int[cols];
		int j = 0;
		for (int i = rows * (cols + 1); i < board.length(); i++)
			colClues[j++] = board.charAt(i) - '0';
		return colClues;
	}

	/**
	 * Extrai as pistas numéricas de cada linha a partir da representação textual
	 * do tabuleiro.
	 *
	 * @param board representação textual compacta do tabuleiro
	 * @param rows número de linhas do tabuleiro
	 * @param cols número de colunas do tabuleiro
	 * @return vetor com o número de segmentos de navio por linha
	 */
	public static int[] parsingRow(String board, int rows, int cols)
	{
		int[] rowClues = new int[rows];
		int j = 0;
		for (int i = cols; j < rows; i += cols + 1)
			rowClues[j++] = board.charAt(i) - '0';
		return rowClues;
	}

	/**
	 * Verifica se ainda existem tabuleiros disponíveis por sortear para as
	 * dimensões definidas neste gerador.
	 *
	 * @return {@code true} se houver pelo menos um tabuleiro disponível; {@code false} caso contrário
	 */
	public boolean hasNextBoard()
	{
		if (rows == 5 && cols == 4)
			return (this.boards5x4 != null);
		if (rows == 4 && cols == 5)
			return (this.boards4x5 != null);
		if (rows == 7 && cols == 3)
			return (this.board7x3_1 != null);
		if (rows == 3 && cols == 7)
			return (this.board3x7_1 != null);
		if (rows == 6 && cols == 6)
			return (this.board6x6_1 != null);
		return false;	
	}

	/**
	 * Gera e devolve o próximo tabuleiro aleatório para as dimensões configuradas,
	 * marcando-o como já utilizado.
	 *
	 * @return instância de {@code ShIPBattle} correspondente ao tabuleiro sorteado,
	 *         ou {@code null} se já não existirem tabuleiros disponíveis
	 */
	public ShIPBattle nextBoard()
	{
		String board = randomBoard(rows, cols);
		if (board == null)
			return null;
		int[] cellsInitiallyFilled = parsingCells(board, rows, cols);
		int[] rowClues = parsingRow(board, rows, cols);
		int[] colClues = parsingCol(board, rows, cols);
		Piece[] initialPieces = parsingPieces(board, rows, cols);
		return (new ShIPBattle(rows, cols, cellsInitiallyFilled, initialPieces, rowClues, colClues));
	}
	
	/**
	 * Constrói um gerador aleatório de tabuleiros de ShIPBattle com as dimensões
	 * especificadas.
	 *
	 * @param rows número de linhas dos tabuleiros a gerar
	 * @param cols número de colunas dos tabuleiros a gerar
	 */
	public ShIPBattleRandom(int rows, int cols)
	{
		this.rows = rows;
		this.cols = cols;
	}
}
