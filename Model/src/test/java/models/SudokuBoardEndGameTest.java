package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class SudokuBoardEndGameTest {

    @Test
    void checkEndGameReturnsFalseForFullButInvalidBoard() throws FillingBoardSudokuException {
        // Arrange: create a full, valid board
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        assertTrue(board.checkEndGame()); // sanity check: a solved board counts as a win

        // Act: copy one cell's value into another cell in the SAME row,
        // so the board is still full but now has a duplicate
        
        int value = board.getField(1,0).getValue();
        board.setField(0,0, value);

        // Assert
        assertFalse(board.checkEndGame());
    }
}