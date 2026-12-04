import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameLibraryTest {
    @Test
    public void testConstructor() {
        // Make a new library
        // Check if there are 0 games
        GameLibrary library = new GameLibrary();
        assertEquals(0, library.getGames().size());
    }

    @Test
    public void testAddGame() {
        // Make a library and a game
        // Add the game to the library
        // Check if there is 1 game and it is the one we added
        GameLibrary library = new GameLibrary();
        Game game = new Game("Minecraft", "Steve");
        library.addGame(game);
        assertEquals(1, library.getGames().size());
        assertEquals(game, library.getGames().get(0));
    }
}
