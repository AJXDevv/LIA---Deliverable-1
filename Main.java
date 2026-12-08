import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GameLibrary library = new GameLibrary();
        int choice = -1;

        while (choice != 0) {
            System.out.println("====================");
            System.out.println("    GAME LIBRARY");
            System.out.println("====================");
            System.out.println("1. List all games");
            System.out.println("2. Search by genre");
            System.out.println("3. Show top-rated game");
            System.out.println("4. View game details");
            System.out.println("5. Rate a game");
            System.out.println("6. Start a game");
            System.out.println("7. Add a game");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    library.listGames();
                    break;
                case 2:
                    for (Genre genre : Genre.values()) {
                        System.out.println(genre);
                    }
                    System.out.print("Enter genre: ");
                    String name = input.nextLine();
                    for (Genre genre : Genre.values()) {
                        if (genre.name().equalsIgnoreCase(name)) {
                            library.searchByGenre(genre);
                        }
                    }
                    break;
                case 3:
                    library.showTopRated();
                    break;
                case 4:
                case 5:
                case 6:
                    for (int i = 0; i < library.getGames().size(); i++) {
                        System.out.println((i + 1) + ". " + library.getGames().get(i).getTitle());
                    }
                    System.out.print("Enter game number: ");
                    if (!input.hasNextInt()) {
                        input.nextLine();
                        break;
                    }
                    int number = input.nextInt();
                    input.nextLine();
                    if (number < 1 || number > library.getGames().size()) {
                        System.out.println("Invalid game number.");
                        break;
                    }
                    Game game = library.getGames().get(number - 1);
                    if (choice == 4) {
                        game.displayInfo();
                    } else if (choice == 5) {
                        System.out.print("Enter rating (0-5): ");
                        if (input.hasNextDouble()) {
                            double rating = input.nextDouble();
                            if (rating >= 0 && rating <= 5) {
                                game.rate(rating);
                            }
                        }
                        input.nextLine();
                    } else {
                        game.startSession();
                    }
                    break;
                case 7:
                    System.out.print("Enter title: ");
                    String title = input.nextLine();
                    System.out.print("Enter characters: ");
                    String characters = input.nextLine();
                    library.addGame(new Game(title, characters));
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
        input.close();
    }
}
