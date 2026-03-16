import java.util.Scanner;

/*
    IMPORTANT: DO NO MAKE ANY CHANGES TO THIS FILE

    Author: Jagadeesh Nandigam
 */

// Driver code for playing the Game of Life game.
public class Driver {
    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Incorrect number of arguments to the program.");
            System.out.println("Correct command usage: java Driver inputfilename");
            System.out.println("Example: java -cp bin Driver blinker.gol (if *.class files are in bin subdirectory)");
            System.exit(1);
        }

        try {
            Scanner scanner = new Scanner(System.in);
            String filename;

            GameOfLife game = new GameOfLife(args[0].trim());
            System.out.println("<<<<< Welcome to the Game of Life >>>>>");
            System.out.println("\n" + game + "\n");

            while (true) {
                System.out.print(
                        "Press n (or return) for next generation, i to iterate, l to load grid, s to save grid, or q to quit >> ");
                String input = scanner.nextLine().trim().toLowerCase();

                switch (input) {
                    case "n", "":
                        game.mutate();
                        System.out.println("\n" + game + "\n");
                        break;

                    case "i":
                        System.out.print("Enter number of iterations: ");
                        int num = Integer.parseInt(scanner.nextLine().trim());
                        for (int i = 0; i < num; i++) {
                            game.mutate();
                            System.out.println("\n" + game + "\n");
                        }
                        break;

                    case "l":
                        System.out.print("Enter filename to load the grid: ");
                        filename = scanner.nextLine().trim();
                        game.loadGrid(filename);
                        System.out.println("New grid loaded from file " + filename);
                        System.out.println("\n" + game + "\n");
                        break;

                    case "s":
                        System.out.print("Enter filename to save the grid: ");
                        filename = scanner.nextLine().trim();
                        game.saveGrid(filename);
                        System.out.println("Grid saved to file " + filename + "\n");
                        break;

                    case "q":
                    default:
                        System.out.println("Exiting the program. Bye.");
                        scanner.close();
                        System.exit(0);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
