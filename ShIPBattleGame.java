/**
 * @author 67377 Gustavo Siqueira
 * @author 67410 Kaoutar Sebbagh
 * Representa uma sessão de jogo de ShIPBattle, gerindo o estado atual do tabuleiro
 * preenchido pelo jogador, a verificação da solução e as dicas disponíveis.
 */
public class ShIPBattleGame {

	private ShIPBattle	board;
	private Piece[][]	boardGame;
	private int	hints;

	/**
	 * Constrói um novo jogo de ShIPBattle a partir de um tabuleiro base e de um
	 * número inicial de dicas, preenchendo automaticamente as peças iniciais.
	 *
	 * @param board tabuleiro de definição do puzzle (dimensões, pistas e solução)
	 * @param hints número de dicas disponíveis para o jogador
	 */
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

	/**
	 * Devolve o número de linhas do tabuleiro deste jogo.
	 *
	 * @return número de linhas do tabuleiro
	 */
	public int rows()
	{
		return board.rows();
	}

	/**
	 * Devolve o número de colunas do tabuleiro deste jogo.
	 *
	 * @return número de colunas do tabuleiro
	 */
	public int columns()
	{
		return board.columns();
	}

	/**
	 * Devolve a pista numérica associada a uma determinada linha do tabuleiro.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @return número de segmentos de navio existentes nessa linha
	 */
	public int getRowClue(int row)
	{
		return this.board.getRowClue(row);
	}

	/**
	 * Devolve a pista numérica associada a uma determinada coluna do tabuleiro.
	 *
	 * @param row índice da coluna (entre {@code 1} e {@code columns()})
	 * @return número de segmentos de navio existentes nessa coluna
	 */
	public int getColClue(int row)
	{
		return this.board.getColClue(row);
	}

	/**
	 * Devolve o número de dicas ainda disponíveis para utilização.
	 *
	 * @return quantidade de dicas restantes
	 */
	public int getAvailableHints()
	{
		return this.hints;
	}

	/**
	 * Verifica se o jogo terminou, ou seja, se todas as casas do tabuleiro atual
	 * coincidem exatamente com a solução.
	 *
	 * @return {@code true} se o tabuleiro estiver totalmente resolvido;
	 *         {@code false} caso contrário
	 */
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

	/**
	 * Indica se uma determinada posição já vinha preenchida de início no tabuleiro.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 * @return {@code true} se a casa contiver uma peça inicial; {@code false} caso contrário
	 */
	public boolean hasInitialPiece(int row, int col)
	{
		return this.board.hasInitialPiece(row, col);
	}

	/**
	 * Devolve a peça inicial colocada numa determinada posição do tabuleiro.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 * @return peça inicial nessa posição, ou {@code null} se não existir
	 */
	public Piece getInitialPiece(int row, int col)
	{
		return this.board.getInitialPiece(row, col);
	}

	/**
	 * Verifica se uma determinada casa do tabuleiro atual está preenchida com alguma peça.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 * @return {@code true} se a casa não estiver vazia; {@code false} caso contrário
	 */
	public boolean isFilled(int row, int col)
	{
		return this.boardGame[row - 1][col - 1] != null;
	}

	/**
	 * Devolve a peça atualmente colocada numa determinada casa do tabuleiro.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 * @return peça presente nessa posição, ou {@code null} se a casa estiver vazia
	 */
	public Piece getPiece(int row, int col)
	{
		return this.boardGame[row - 1][col - 1];
	}

	/**
	 * Coloca uma peça numa determinada casa do tabuleiro de jogo.
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 * @param piece peça a colocar na posição indicada
	 */
	public void fill(int row, int col, Piece piece)
	{
		this.boardGame[row - 1][col - 1] = piece;
	}

	/**
	 * Remove a peça colocada numa determinada casa, deixando-a vazia ({@code null}).
	 *
	 * @param row índice da linha (entre {@code 1} e {@code rows()})
	 * @param col índice da coluna (entre {@code 1} e {@code columns()})
	 */
	public void unfill(int row, int col)
	{
		this.boardGame[row - 1][col - 1] = null;
	}

	/**
	 * Preenche com água ({@link Piece#WATER}) as casas de uma linha específica.
	 *
	 * @param row índice da linha a preencher (entre {@code 1} e {@code rows()})
	 */
	public void fillRowWithWater(int row)
	{
		for (int j = 0; j < this.board.columns(); j++)
			if (this.boardGame[row - 1][j] == null)
			this.boardGame[row - 1][j] = Piece.WATER;
	}

	/**
	 * Preenche com água ({@link Piece#WATER}) as casas de uma coluna específica.
	 *
	 * @param col índice da coluna a preencher (entre {@code 1} e {@code columns()})
	 */
	public void fillColWithWater(int col)
	{
		for (int j = 0; j < this.board.rows(); j++)
			if (this.boardGame[j][col-1] == null)
				this.boardGame[j][col - 1] = Piece.WATER;
	}

	/**
	 * Preenche com água ({@link Piece#WATER}) todas as casas que ainda estejam
	 * vazias em todo o tabuleiro.
	 */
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

	/**
	 * Consome uma dica e verifica se todas as peças colocadas até ao momento
	 * estão corretas face à solução do tabuleiro.
	 *
	 * @return {@code true} se nenhuma casa preenchida contrariar a solução;
	 *         {@code false} se existir pelo menos uma peça errada
	 */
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

	/**
	 * Devolve uma representação textual do estado atual do jogo, incluindo o estado
	 * de resolução, a grelha com as pistas das linhas e colunas e as dicas restantes.
	 *
	 * @return representação em {@code String} do estado atual do tabuleiro de jogo
	 */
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
