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
        games.add(game);
    }

    public void listGames() {
        for (Game game : games) {
            System.out.println(game);
        }
    }

    public void showTopRated() {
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
