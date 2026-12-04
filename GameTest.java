import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    @Test
    public void testConstructor() {
        Game game = new Game("Minecraft", "Steve");
        assertEquals("Minecraft", game.getTitle());
        assertEquals(0.0, game.getRating(), 0.001);
    }

    @Test
    public void testRate() {
        Game game = new Game("Minecraft", "Steve");
        game.rate(5.0);
        assertEquals(5.0, game.getRating(), 0.001);
    }
}
