import java.util.ArrayList;

public class GameLibrary {
    private ArrayList<Game> games;

    public GameLibrary() {
        games = new ArrayList<Game>();
    }

    public ArrayList<Game> getGames() {
        return games;
    }

    public void setGames(ArrayList<Game> games) {
        this.games = games;
    }

    public void addGame(Game game) {
        // Put the game in the list
        games.add(game);
    }

    public void listGames() {
        // Go through the list and print each game
        for (Game game : games) {
            System.out.println(game);
        }
    }

    public void showTopRated() {
        // If there are no games, stop
        // Start with the first game as the best game
        // Go through the games
        // If a game has a higher rating, make it the best game
        // Print the best game
        if (games.size() == 0) {
            return;
        }
        Game best = games.get(0);
        for (Game game : games) {
            if (game.getRating() > best.getRating()) {
                best = game;
            }
        }
        System.out.println(best);
    }

    public void searchByGenre(Genre genre) {
        // Go through the game list
        // If the genre matches, print the game
        for (Game game : games) {
            if (game.getGenre() == genre) {
                System.out.println(game);
            }
        }
    }

    public String toString() {
        return games.toString();
    }

    public boolean equals(Object obj) {
        // Check if the other object is a game library
        // If not, return false
        // Check if both game lists are the same
        if (!(obj instanceof GameLibrary)) {
            return false;
        }
        GameLibrary other = (GameLibrary) obj;
        return games.equals(other.games);
    }

    public int hashCode() {
        return games.hashCode();
    }
}
