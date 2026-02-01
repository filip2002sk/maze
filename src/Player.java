public class Player {
    public static final char PLAYER = 'P';

    private int row;
    private int col;

    public Player(int startRow, int startCol) {
        this.row = startRow;
        this.col = startCol;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    // Moves player if next position is not a wall
    public void move(char direction, Maze maze) {
        int newRow = row;
        int newCol = col;

        switch (direction) {
            case 'W': newRow--; break;
            case 'S': newRow++; break;
            case 'A': newCol--; break;
            case 'D': newCol++; break;
        }

        if (maze.getCell(newRow, newCol) != Maze.WALL) {
            if (maze.getCell(row, col) != Maze.EXIT) {
                maze.setCell(row, col, Maze.PATH);
            }

            row = newRow;
            col = newCol;

            if (maze.getCell(row, col) != Maze.EXIT) {
                maze.setCell(row, col, PLAYER);
            }
        }

        if (maze.getCell(newRow, newCol) == Maze.WALL) {
            System.out.println("You hit the wall!");
        }
    }
}
