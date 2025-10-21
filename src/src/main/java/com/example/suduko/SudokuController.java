package com.example.sudoku;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class SudokuController {

    private static final int SIZE = 9;

    @PostMapping("/solve")
    public int[][] solveSudoku(@RequestBody int[][] board) {
        if (solve(board))
            return board;
        else
            return new int[][]{{-1}}; // No solution
    }

    private boolean solve(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= SIZE; num++) {
                        if (isValid(board, row, col, num)) {
                            board[row][col] = num;
                            if (solve(board))
                                return true;
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(int[][] board, int row, int col, int num) {
        for (int x = 0; x < SIZE; x++)
            if (board[row][x] == num || board[x][col] == num)
                return false;

        int startRow = row - row % 3, startCol = col - col % 3;
        for (int i = startRow; i < startRow + 3; i++)
            for (int j = startCol; j < startCol + 3; j++)
                if (board[i][j] == num)
                    return false;
        return true;
    }
}
