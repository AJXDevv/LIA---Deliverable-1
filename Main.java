import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GameLibrary library = new GameLibrary();
        Game game1 = new SinglePlayerGame("God of War", "Kratos", "Ragnarok", true);
        game1.setGenre(Genre.ACTION);
        game1.setAgeRating(AgeRating.AGE_18_PLUS);
        game1.rate(4.8);
        library.addGame(game1);

        Game game2 = new SinglePlayerGame("Uncharted 4", "Nathan Drake", "A Thief's End", true);
        game2.setGenre(Genre.ADVENTURE);
        game2.setAgeRating(AgeRating.AGE_15_PLUS);
        game2.rate(4.7);
        library.addGame(game2);

        Game game3 = new MultiplayerGame("Rocket League", "Cars", 8, true);
        game3.setGenre(Genre.SPORTS);
        game3.setAgeRating(AgeRating.AGE_10_PLUS);
        game3.rate(4.5);
        library.addGame(game3);

        Game game4 = new MultiplayerGame("Mario Kart 8 Deluxe", "Mario, Luigi", 12, true);
        game4.setGenre(Genre.RACING);
        game4.setAgeRating(AgeRating.AGE_10_PLUS);
        game4.rate(4.6);
        library.addGame(game4);

        Game game5 = new MultiplayerGame("Fortnite", "Jonesy", 100, true);
        game5.setGenre(Genre.ACTION);
        game5.setAgeRating(AgeRating.AGE_15_PLUS);
        game5.rate(4.2);
        library.addGame(game5);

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
                System.out.println("Invalid choice.");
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
                            } else {
                                System.out.println("Invalid rating.");
                            }
                        } else {
                            System.out.println("Invalid rating.");
                        }
                        input.nextLine();
                    } else {
                        game.startSession();
                    }
                    break;
                case 7:
                    System.out.print("Enter title: ");
                    String title = input.nextLine();
                    if (title.trim().isEmpty()) {
                        System.out.println("Invalid title.");
                        break;
                    }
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
