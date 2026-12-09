import java.util.Random;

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
	

	private 	 String board6x6_1 = 
					"..X...4"
                  + "......0"
                  + "......4"
                  + "......0"
                  + "......1"
                  + "......1"
                  + "311221";

	private 	 String board7x3_1 = 
					"T..1"
                  + "..X1"
                  + "...1"
                  + "...1"
                  + "..T2"
                  + "MX.2"
                  + "...2"
                  + "604";

	private 	 String board3x7_1 = 
					".......6"
                  + ".......0"
                  + ".......4"
                  + "2221111";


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

	public static int[] parsingCol(String board, int rows, int cols)
	{
		int[] colClues = new int[cols];
		int j = 0;
		for (int i = rows * (cols + 1); i < board.length(); i++)
			colClues[j++] = board.charAt(i) - '0';
		return colClues;
	}

	public static int[] parsingRow(String board, int rows, int cols)
	{
		int[] rowClues = new int[rows];
		int j = 0;
		for (int i = cols; j < rows; i += cols + 1)
			rowClues[j++] = board.charAt(i) - '0';
		return rowClues;
	}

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

	public ShIPBattle nextBoard()
	{
		System.out.println(rows + " x " + cols);
		String board = randomBoard(rows, cols);
		if (board == null)
			return null;
		int[] cellsInitiallyFilled = parsingCells(board, rows, cols);
		int[] rowClues = parsingRow(board, rows, cols);
		int[] colClues = parsingCol(board, rows, cols);
		Piece[] initialPieces = parsingPieces(board, rows, cols);
		return (new ShIPBattle(rows, cols, cellsInitiallyFilled, initialPieces, rowClues, colClues));
	}
	
	public ShIPBattleRandom(int rows, int cols)
	{
		this.rows = rows;
		this.cols = cols;
	}
}
