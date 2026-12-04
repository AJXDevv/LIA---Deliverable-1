import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameLibraryTest {
    @Test
    public void testConstructor() {
        GameLibrary library = new GameLibrary();
        assertEquals(0, library.getGames().size());
    }

    @Test
    public void testAddGame() {
        GameLibrary library = new GameLibrary();
        Game game = new Game("Minecraft", "Steve");
        library.addGame(game);
        assertEquals(1, library.getGames().size());
        assertEquals(game, library.getGames().get(0));
    }
}
