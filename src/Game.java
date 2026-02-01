import java.util.Scanner;

public class Game {
    private Maze maze;
    private Player player;
    private Scanner scanner;

    public Game() {
        scanner = new Scanner(System.in);
    }

    public void start() {
        int size = chooseDifficulty();

        maze = new Maze(size);
        player = new Player(1, 1);

        maze.setCell(1, 1, Player.PLAYER);

        gameLoop();
    }

    private void gameLoop() {
        while (true) {
            maze.print();

            System.out.print("Move (W/A/S/D): ");
            String input = scanner.nextLine().toUpperCase();

            if (!InputUtil.isValidMove(input)) {
                System.out.println("Invalid input!");
                continue;
            }

            player.move(input.charAt(0), maze);

            if (maze.getCell(player.getRow(), player.getCol()) == Maze.EXIT) {
                maze.print();
                System.out.println("You escaped the maze!");
                break;
            }
        }
    }

    private int chooseDifficulty() {
        while (true) {
            System.out.println("Choose difficulty:");
            System.out.println("1 - Easy");
            System.out.println("2 - Medium");
            System.out.println("3 - Hard");
            System.out.print("Choice: ");

            switch (scanner.nextLine()) {
                case "1": return 10;
                case "2": return 15;
                case "3": return 20;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
