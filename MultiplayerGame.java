public class MultiplayerGame extends Game {
    private int maxPlayers;
    private boolean isOnline;

    public MultiplayerGame(String title, String characterNames, int maxPlayers, boolean isOnline) {
        super(title, characterNames);
        this.maxPlayers = maxPlayers;
        this.isOnline = isOnline;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public boolean getIsOnline() {
        return isOnline;
    }

    public void setIsOnline(boolean isOnline) {
        this.isOnline = isOnline;
    }

    public void joinGame() {
        // Print that the player is joining the game
        System.out.println("Joining " + getTitle());
    }

    public String toString() {
        return super.toString() + " - Max players: " + maxPlayers;
    }
}
