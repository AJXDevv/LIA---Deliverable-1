public class SinglePlayerGame extends Game {
    private String storyName;
    private boolean storyMode;

    public SinglePlayerGame(String title, String characterNames, String storyName, boolean storyMode) {
        super(title, characterNames);
        this.storyName = storyName;
        this.storyMode = storyMode;
    }

    public String getStoryName() {
        return storyName;
    }

    public void setStoryName(String storyName) {
        this.storyName = storyName;
    }

    public boolean getStoryMode() {
        return storyMode;
    }

    public void setStoryMode(boolean storyMode) {
        this.storyMode = storyMode;
    }

    public void playStory() {
        // If story mode is on, print the story name
        if (storyMode) {
            System.out.println(storyName);
        }
    }

    public String toString() {
        return super.toString() + " - " + storyName;
    }
}
