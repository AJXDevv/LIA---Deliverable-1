import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    @Test
    public void testConstructor() {
        // Make a Minecraft game with Steve
        // Check the title and make sure the rating starts at 0
        Game game = new Game("Minecraft", "Steve");
        assertEquals("Minecraft", game.getTitle());
        assertEquals(0.0, game.getRating(), 0.001);
    }

    @Test
    public void testRate() {
        // Make a game and give it a rating of 5
        // Check if the rating is now 5
        Game game = new Game("Minecraft", "Steve");
        game.rate(5.0);
        assertEquals(5.0, game.getRating(), 0.001);
    }
}
