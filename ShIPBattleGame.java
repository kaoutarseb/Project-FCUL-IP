public class ShIPBattleGame {

	private ShIPBattle	board;
	private Piece[][]	boardGame;
	private final int	hints;

	public ShIPBattleGame(ShIPBattle board, int hints)
	{
		this.hints = hints;
		this.board = board;

		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.rows(); j++)
				boardGame[i][j] = board.getInitialPiece(i + 1, j + 1);
		}
	}

	public int rows()
	{
		return board.rows();
	}

	public int columns()
	{
		return board.columns();
	}

	public int getRowClue(int row)
	{
		return this.board.getRowClue(row);
	}

	public int getColClue(int row)
	{
		return this.board.getColClue(row);
	}

	public int getAvailableHints()
	{
		return this.hints;
	}

	public boolean isOver()
	{
		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.rows(); j++)
			{
				if (this.board.getPieceOfSolution(i + 1, j + 1) != this.boardGame[i + 1][j + 1])
					return false;
			}
		}
		return true;
	}

	public boolean hasInitialPiece(int row, int col)
	{
		return this.board.hasInitialPiece(row, col);
	}

	public Piece getInitialPiece(int row, int col)
	{
		return this.board.getInitialPiece(row, col);
	}

	public boolean isFilled(int row, int col)
	{
		t
	}
}
