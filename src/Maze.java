import java.util.Random;

public class Maze {
    public static final char WALL = '#';
    public static final char PATH = ' ';
    public static final char EXIT = 'E';

    private char[][] grid;
    private int size;

    // Constructor creates and generates the maze
    public Maze(int size) {
        this.size = size;
        this.grid = new char[size][size];
        generate();
    }

    // Random maze generation
    private void generate() {
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                // Border walls
                if (i == 0 || j == 0 || i == size - 1 || j == size - 1) {
                    grid[i][j] = WALL;
                } else {
                    grid[i][j] = random.nextInt(100) < 30 ? WALL : PATH;
                }
            }
        }

        // Exit position
        grid[size - 2][size - 2] = EXIT;
    }

    public char getCell(int row, int col) {
        return grid[row][col];
    }

    public void setCell(int row, int col, char value) {
        grid[row][col] = value;
    }

    public int getSize() {
        return size;
    }

    public int getExitRow() {
        return size - 2;
    }

    public int getExitCol() {
        return size - 2;
    }

    // Prints maze to console
    public void print() {
        for (char[] row : grid) {
            for (char cell : row) {
                System.out.print(cell);
            }
            System.out.println();
        }
    }
}
