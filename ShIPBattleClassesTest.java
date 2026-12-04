import java.util.Arrays;

/**
 * The {@code ShIPBattleClassesTest} tests the main elements of the second
 * IP2627 project.
 *
 * Compile: javac ShIPBattleClassesTest.java
 * Execute: java  ShIPBattleClassesTest
 *
 * @author IP 2026/27
 * @version 1
 */
public class ShIPBattleClassesTest {

    public static void main(String[] args) {
        System.out.println("Testing ShIPBattle classes \n");

        testShIPBattle();
        testShIPBattleGame();
        testShIPBattleRandom();
    }

    private static void testShIPBattle() {
        System.out.println("-----Testing ShIPBattle class--------------------");
        testDefinesBoard();
        testGetInitialPiece();
        testGetPiece();
        testToString();
        testSamePieces();
        System.out.println("----------------------------------------------------");
    }

    private static void testShIPBattleGame() {
        System.out.println("-----Testing ShIPBattleGame class--------------------");
        testHasInitialPieceGame();
        testIsFilled();
        testGetPieceGame();
        testFillRowColWithWater();
        testCheckIfCorrect();
        System.out.println("----------------------------------------------------");
    }

    private static void testShIPBattleRandom() {
        System.out.println("-----Testing ShIPBattleRandom class---------------");
        testNext();
        System.out.println("----------------------------------------------------");
    }

    //////////////////////////////////////////////////////////////////////
    ///
    ///     Tests for ShIPBattle class
    ///
    /////////////////////////////////////////////////////////////////////////

    private static void testDefinesBoard() {
        String methodName = "ShIPBattle.definesBoard";
        System.out.println("Testing " + methodName);
        boolean error = false;
        boolean expected;
        boolean obtained;

        // too small
        int rows = 2;
        int cols = 2;
        int[] cells = {};
        Piece[] pieces = {};
        int[] rowClues = {5, 5};
        int[] colClues = {5, 5};
        expected = false;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // arrays with different lengths
        rows = 4;
        cols = 5;
        cells = new int[] {2};
        pieces = new Piece[] {};
        rowClues = new int[] {4, 1, 3, 2};
        colClues = new int[] {4, 0, 2, 1, 3};
        expected = false;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // duplicate cells
        cells = new int[] {2, 2};
        pieces = new Piece[] {Piece.LEFT, Piece.WATER};
        expected = false;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // clue sums not 10
        cells = new int[] {2, 13, 19};
        pieces = new Piece[] {Piece.LEFT, Piece.WATER, Piece.BOTTOM};
        rowClues = new int[] {4, 1, 3, 1};
        expected = false;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(rowClues), Arrays.toString(colClues)) || error;

        // no unique solution
        cells = new int[] {1};
        pieces = new Piece[] {Piece.WATER};
        rowClues = new int[] {1, 4, 3, 2, 0};
        colClues = new int[] {4, 0, 2, 1, 3};
        expected = false;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // a good board 4x5
        cells = new int[] {2, 13, 19};
        pieces = new Piece[] {Piece.LEFT, Piece.WATER, Piece.BOTTOM};
        rowClues = new int[] {4, 1, 3, 2};
        colClues = new int[] {4, 0, 2, 1, 3};
        expected = true;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // a good board 5x4
        rows = 5;
        cols = 4;
        cells = new int[] {0, 3, 11, 13, 15, 16};
        pieces = new Piece[] {
                Piece.LEFT, Piece.RIGHT, Piece.TOP, Piece.WATER, Piece.MIDDLE, Piece.LEFT
        };
        rowClues = new int[] {4, 0, 2, 1, 3};
        colClues = new int[] {2, 3, 1, 4};
        expected = true;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        // another good board 5x4
        cells = new int[] {9};
        pieces = new Piece[] {Piece.MIDDLE};
        rowClues = new int[] {4, 0, 3, 0, 3};
        colClues = new int[] {3, 3, 2, 2};
        expected = true;
        obtained = ShIPBattle.definesBoard(rows, cols, cells, pieces, rowClues, colClues);
        error = checkEqual(expected, obtained, Arrays.toString(cells), Arrays.toString(pieces)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testGetInitialPiece() {
        String methodName = "ShIPBattle.getInitialPiece / hasInitialPiece";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattle board = oneBoard4x5();

        int row = 1;
        int col = 3;
        boolean expectedHas = true;
        boolean obtainedHas = board.hasInitialPiece(row, col);
        error = checkEqual(expectedHas, obtainedHas, Integer.toString(row), Integer.toString(col)) || error;
        Piece expected = Piece.LEFT;
        Piece obtained = board.getInitialPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 3;
        col = 4;
        expectedHas = true;
        obtainedHas = board.hasInitialPiece(row, col);
        error = checkEqual(expectedHas, obtainedHas, Integer.toString(row), Integer.toString(col)) || error;
        expected = Piece.WATER;
        obtained = board.getInitialPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 1;
        col = 1;
        expectedHas = false;
        obtainedHas = board.hasInitialPiece(row, col);
        error = checkEqual(expectedHas, obtainedHas, Integer.toString(row), Integer.toString(col)) || error;

        board = oneBoard5x4();
        row = 1;
        col = 1;
        expected = Piece.LEFT;
        obtained = board.getInitialPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testGetPiece() {
        String methodName = "ShIPBattle.getPieceOfSolution / getRowClue / getColClue";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattle board = oneBoard4x5();

        int row = 1;
        int col = 1;
        Piece expected = Piece.TOP;
        Piece obtained = board.getPieceOfSolution(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 1;
        col = 3;
        expected = Piece.LEFT;
        obtained = board.getPieceOfSolution(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 3;
        col = 3;
        expected = Piece.CIRCLE;
        obtained = board.getPieceOfSolution(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        error = checkEqual(4, board.getRowClue(1), "row1") || error;
        error = checkEqual(0, board.getColClue(2), "col2") || error;

        board = oneBoard5x4();
        row = 3;
        col = 2;
        expected = Piece.CIRCLE;
        obtained = board.getPieceOfSolution(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;
        row = 3;
        col = 4;
        expected = Piece.TOP;
        obtained = board.getPieceOfSolution(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testToString() {
        String methodName = "ShIPBattle.toString";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattle board = oneBoard4x5();
        String expected = "..L.. 4\n"
                + "..... 1\n"
                + "...X. 3\n"
                + "....B 2\n"
                + "40213\n";
        String obtained = board.toString();
        error = !obtained.equals(expected) || error;
        if (!obtained.equals(expected)) {
            System.out.println(">>> expected:\n" + expected);
            System.out.println(">>> obtained:\n" + obtained);
        }

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testSamePieces() {
        String methodName = "ShIPBattle.samePieces";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattle board1 = oneBoard4x5();
        ShIPBattle board2 = oneBoard4x5();
        boolean expected = true;
        boolean obtained = board1.samePieces(board2);
        error = checkEqual(expected, obtained, "same 4x5") || error;

        ShIPBattle board3 = oneBoard5x4();
        expected = false;
        obtained = board1.samePieces(board3);
        error = checkEqual(expected, obtained, "4x5 vs 5x4") || error;

        ShIPBattle board4 = anotherBoard5x4();
        expected = false;
        obtained = board3.samePieces(board4);
        error = checkEqual(expected, obtained, "two different 5x4") || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    //////////////////////////////////////////////////////////////////////
    ///
    ///     Tests for ShIPBattleGame class
    ///
    /////////////////////////////////////////////////////////////////////////

    private static void testHasInitialPieceGame() {
        String methodName = "ShIPBattleGame.hasInitialPiece";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleGame game = new ShIPBattleGame(oneBoard4x5(), 4);

        int row = 1;
        int col = 3;
        boolean expected = true;
        boolean obtained = game.hasInitialPiece(row, col);
        error = checkEqual(expected, obtained, Integer.toString(row), Integer.toString(col)) || error;

        row = 4;
        col = 5;
        expected = true;
        obtained = game.hasInitialPiece(row, col);
        error = checkEqual(expected, obtained, Integer.toString(row), Integer.toString(col)) || error;

        row = 2;
        col = 2;
        expected = false;
        obtained = game.hasInitialPiece(row, col);
        error = checkEqual(expected, obtained, Integer.toString(row), Integer.toString(col)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testIsFilled() {
        String methodName = "ShIPBattleGame.isFilled";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleGame game = new ShIPBattleGame(oneBoard4x5(), 4);

        int row = 1;
        int col = 3;
        boolean expected = true;
        boolean obtained = game.isFilled(row, col);
        error = checkEqual(expected, obtained, Integer.toString(row), Integer.toString(col)) || error;

        row = 1;
        col = 1;
        game.fill(row, col, Piece.TOP);
        expected = true;
        obtained = game.isFilled(row, col);
        error = checkEqual(expected, obtained, game.toString(), Integer.toString(row), Integer.toString(col)) || error;

        row = 2;
        col = 4;
        game.fill(row, col, Piece.WATER);
        expected = true;
        obtained = game.isFilled(row, col);
        error = checkEqual(expected, obtained, game.toString(), Integer.toString(row), Integer.toString(col)) || error;

        row = 2;
        col = 4;
        game.unfill(row, col);
        expected = false;
        obtained = game.isFilled(row, col);
        error = checkEqual(expected, obtained, game.toString(), Integer.toString(row), Integer.toString(col)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testGetPieceGame() {
        String methodName = "ShIPBattleGame.getPiece";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleGame game = new ShIPBattleGame(oneBoard4x5(), 4);

        int row = 1;
        int col = 3;
        Piece expected = Piece.LEFT;
        Piece obtained = game.getPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 1;
        col = 1;
        game.fill(row, col, Piece.TOP);
        expected = Piece.TOP;
        obtained = game.getPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        row = 2;
        col = 1;
        game.fill(row, col, Piece.WATER);
        expected = Piece.WATER;
        obtained = game.getPiece(row, col);
        error = checkEqual(expected.ordinal(), obtained.ordinal(), Integer.toString(row), Integer.toString(col)) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testFillRowColWithWater() {
        String methodName = "ShIPBattleGame.fillRowWithWater / fillColWithWater";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleGame game = new ShIPBattleGame(oneBoard4x5(), 4);
        game.fill(1, 1, Piece.TOP);
        game.fillRowWithWater(2);

        boolean expected = true;
        boolean obtained = game.isFilled(2, 1) && game.getPiece(2, 1) == Piece.WATER;
        error = checkEqual(expected, obtained, "row2 water") || error;
        obtained = game.isFilled(2, 5) && game.getPiece(2, 5) == Piece.WATER;
        error = checkEqual(expected, obtained, "row2 col5 water") || error;
        // initial piece on row 1 must remain
        obtained = game.getPiece(1, 3) == Piece.LEFT;
        error = checkEqual(expected, obtained, "initial L kept") || error;

        game.fillColWithWater(2);
        obtained = game.isFilled(3, 2) && game.getPiece(3, 2) == Piece.WATER;
        error = checkEqual(expected, obtained, "col2 water") || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    private static void testCheckIfCorrect() {
        String methodName = "ShIPBattleGame.checkIfCorrectUsingHint";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleGame game = new ShIPBattleGame(oneBoard4x5(), 4);
        game.fill(1, 1, Piece.TOP);
        game.fill(1, 2, Piece.WATER);
        game.fill(1, 4, Piece.MIDDLE);
        game.fill(1, 5, Piece.RIGHT);

        boolean expected = true;
        int expectedHints = 3;
        boolean obtained = game.checkIfCorrectUsingHint();
        int obtainedHints = game.getAvailableHints();
        error = checkEqual(expected, obtained, game.toString()) || error;
        error = checkEqual(expectedHints, obtainedHints, game.toString()) || error;

        // wrong piece
        game.fill(2, 1, Piece.CIRCLE);
        expected = false;
        expectedHints = 2;
        obtained = game.checkIfCorrectUsingHint();
        obtainedHints = game.getAvailableHints();
        error = checkEqual(expected, obtained, game.toString()) || error;
        error = checkEqual(expectedHints, obtainedHints, game.toString()) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    //////////////////////////////////////////////////////////////////////
    ///
    ///     Tests for ShIPBattleRandom class
    ///
    /////////////////////////////////////////////////////////////////////////

    private static void testNext() {
        String methodName = "ShIPBattleRandom.nextBoard";
        System.out.println("Testing " + methodName);
        boolean error = false;

        ShIPBattleRandom gen = new ShIPBattleRandom(4, 5);
        int count = 0;
        int found = 0;
        while (gen.hasNextBoard()) {
            ShIPBattle board = gen.nextBoard();
            count++;
            if (board.samePieces(oneBoard4x5()))
                found++;
        }
        error = checkEqual(true, count >= 2, "Boards 4x5 available > " + count) || error;
        error = checkEqual(true, found == 1, "Required board 4x5 available > " + found) || error;

        gen = new ShIPBattleRandom(5, 4);
        count = 0;
        found = 0;
        while (gen.hasNextBoard()) {
            ShIPBattle board = gen.nextBoard();
            count++;
            if (board.samePieces(oneBoard5x4()) || board.samePieces(anotherBoard5x4()))
                found++;
        }
        error = checkEqual(true, count >= 2, "Boards 5x4 available > " + count) || error;
        error = checkEqual(true, found == 2, "Required board 5x4 available > " + found) || error;

        System.out.println(methodName + ": " + (error ? "FAIL" : "PASS"));
    }

    /////////////////////////////////////////////////////////
    // Boards used in these tests
    ////////////////////////////////////////////////////////

    private static ShIPBattle oneBoard4x5() {
        int rows = 4;
        int cols = 5;
        int[] cells = new int[] {2, 13, 19};
        Piece[] pieces = new Piece[] {Piece.LEFT, Piece.WATER, Piece.BOTTOM};
        int[] rowClues = new int[] {4, 1, 3, 2};
        int[] colClues = new int[] {4, 0, 2, 1, 3};
        return new ShIPBattle(rows, cols, cells, pieces, rowClues, colClues);
    }

    private static ShIPBattle oneBoard5x4() {
        int rows = 5;
        int cols = 4;
        int[] cells = new int[] {0, 3, 11, 13, 15, 16};
        Piece[] pieces = new Piece[] {
                Piece.LEFT, Piece.RIGHT, Piece.TOP, Piece.WATER, Piece.MIDDLE, Piece.LEFT
        };
        int[] rowClues = new int[] {4, 0, 2, 1, 3};
        int[] colClues = new int[] {2, 3, 1, 4};
        return new ShIPBattle(rows, cols, cells, pieces, rowClues, colClues);
    }

    private static ShIPBattle anotherBoard5x4() {
        int rows = 5;
        int cols = 4;
        int[] cells = new int[] {9};
        Piece[] pieces = new Piece[] {Piece.MIDDLE};
        int[] rowClues = new int[] {4, 0, 3, 0, 3};
        int[] colClues = new int[] {3, 3, 2, 2};
        return new ShIPBattle(rows, cols, cells, pieces, rowClues, colClues);
    }

    /////////////////////////////////////////////////////////
    // auxiliary procedures for helping to write the tests
    /////////////////////////////////////////////////////////

    private static boolean checkEqual(int expected, int obtained, String... args) {
        boolean error = false;
        if (obtained != expected) {
            System.out.println(Arrays.toString(args));
            System.out.printf(">>> expected: %d obtained: %d %n", expected, obtained);
            error = true;
        }
        return error;
    }

    private static boolean checkEqual(boolean expected, boolean obtained, String... args) {
        boolean error = false;
        if (expected != obtained) {
            System.out.println(Arrays.toString(args));
            System.out.printf(">>> expected: %b obtained: %b %n", expected, obtained);
            error = true;
        }
        return error;
    }
}
