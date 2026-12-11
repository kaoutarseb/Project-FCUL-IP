public class ShIPBattleGame {

	private ShIPBattle	board;
	private Piece[][]	boardGame;
	private int	hints;

	public ShIPBattleGame(ShIPBattle board, int hints)
	{
		this.hints = hints;
		this.board = board;
		this.boardGame = new Piece[this.board.rows()][this.board.columns()];

		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.columns(); j++)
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
			for (int j = 0; j < this.board.columns(); j++)
			{
				if (this.board.getPieceOfSolution(i + 1, j + 1) != this.boardGame[ i ][ j ])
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
		return this.boardGame[row - 1][col - 1] != null;
	}

	public Piece getPiece(int row, int col)
	{
		return this.boardGame[row - 1][col - 1];
	}

	public void fill(int row, int col, Piece piece)
	{
		this.boardGame[row - 1][col - 1] = piece;
	}

	public void unfill(int row, int col)
	{
		this.boardGame[row - 1][col - 1] = null;
	}

	public void fillRowWithWater(int row)
	{
		for (int j = 0; j < this.board.columns(); j++)
			this.boardGame[row - 1][j] = Piece.WATER;
	}

	public void fillColWithWater(int col)
	{
		for (int j = 0; j < this.board.rows(); j++)
			this.boardGame[j][col - 1] = Piece.WATER;
	}

	public void fillRemainingWithWater()
	{
		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.columns(); j++)
			{
				if (this.boardGame[i][j] == null)
					fill(i + 1, j + 1, Piece.WATER);
			}
		}
	}

	public boolean checkIfCorrectUsingHint()
	{
		this.hints--;
		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.columns(); j++)
			{
				if (this.boardGame[i][j] != null && this.board.getPieceOfSolution(i + 1, j + 1) != this.boardGame[i][j])
					return false;
			}
		}
		return true;
	}

	public String toString()
	{
		StringBuilder str = new StringBuilder();
	
		if (this.isOver())
			str.append("Tabuleiro resolvido\n");
		else
			str.append("Tabuleiro ainda não resolvido\n");
		for (int i = 0; i < this.board.rows(); i++)
		{
			for (int j = 0; j < this.board.columns(); j++){
				if (isFilled(i + 1,j + 1))
					str.append(getPiece(i + 1, j + 1).toChar());
				else
					str.append('.');
			}str.append(' ').append(this.board.getRowClue(i + 1)).append('\n');
		}
		for (int i = 1; i <= this.board.columns(); i++)
			str.append(this.board.getColClue(i));
		str.append('\n').append(this.hints).append(" dicas disponiveis.");
		return str.toString();
	}
	
}
