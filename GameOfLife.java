import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/*
    Author(s): Aleksandr Blain, Dom Pathuis
 */

// This class implements the board and game logic for Game of Life game.
public class GameOfLife {

    // instance variable for game grid
    private int[][] grid;

    // Constructor that prepares the game board with data read from the file
    // specified.
    // DO NOT MAKE ANY CHANGES TO THIS METHOD
    public GameOfLife(String filename) throws FileNotFoundException {
        loadGrid(filename);
    }

    // Return the number of rows of the grid
    public int getRows() {
        return grid.length;
    }

    // Returns the number of columns of the grid
    public int getCols() {
        return grid[0].length;
    }

    // Reads data from the specified file, instantiates the grid, and initializes
    // the grid with data read from the file.
    public void loadGrid(String filename) throws FileNotFoundException {

	    Scanner input = new Scanner(new File(filename));

	    int rows = input.nextInt();
	    int cols = input.nextInt();

	    grid = new int[rows][cols];
       	    for (int i = 0; i < rows; i++) {
	    	for (int j = 0; j < cols; j++){
			grid[i][j] = input.nextInt();
	    }
	}
	    input.close();
    }
    // Saves the current grid to the file specified.
    public void saveGrid(String filename) throws IOException {
        PrintWriter output = new PrintWriter(new File(filename));

        output.print(getRows() + " " + getCols());

        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                output.print(" " + grid[i][j]);
        }
    }

    output.close();
}
    // Mutates the grid to the next generation.
    public void mutate() {
        int rows = grid.length;
        int cols = grid[0].length;

        // make a temporary grid
        int[][] temp = new int[rows][cols];

        for (int i = 0; i < rows; i++){
		for (int j = 0; j < cols; j++){
			int neighbors = getNbrNeighbors(i,j);
			
			if (grid[i][j] == 1){
				if (neighbors < 2 || neighbors > 3){
					temp[i][j] = 0;}
				else{
					temp[i][j] = 1;}
			}
			else {
				if (neighbors == 3){
					temp[i][j] = 1;}
				else {
					temp[i][j] = 0;
				}
			}
		}
	}
        // set grid instance variable to temp grid
        grid = temp;
    }

    // Return the number of neighbors for cell at grid[row][col]
    public int getNbrNeighbors(int row, int col) {
        int nbrNeighbors = 0;

        for (int r = row - 1; r <= row + 1; r++){
		for (int c = col - 1; c <= col + 1; c++){
			if (r >= 0 && r < getRows() && c >= 0 && c < getCols()){
				if (!(r == row && c == col) && grid[r][c] == 1){
					nbrNeighbors++;}
			}
		}
	}
        return nbrNeighbors;
    }

    // Return a string representation of the grid data.
    // IMPORTANT: DO NOT MAKEY ANY CHANGES TO THIS METHOD
    public String toString() {
        String result = "";
        int rows = getRows();
        int cols = getCols();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 0) {
                    result += " . ";
                } else {
                    result += " X ";
                }
            }
            result = result.stripTrailing() + "\n";
        }
        return result.stripTrailing();
    }
}
