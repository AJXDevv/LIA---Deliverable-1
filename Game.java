public class Game {
    private String title;
    private String characterNames;
    private double rating;
    private Genre genre;
    private AgeRating ageRating;

    public Game(String title, String characterNames) {
        this.title = title;
        this.characterNames = characterNames;
        this.rating = 0.0;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public AgeRating getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(AgeRating ageRating) {
        this.ageRating = ageRating;
    }

    public String getTitle() {
        return title;
    }

    public String getCharacterNames() {
        return characterNames;
    }

    public double getRating() {
        return rating;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCharacterNames(String characterNames) {
        this.characterNames = characterNames;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void rate(double rating) {
        // Set the rating to the number entered
        this.rating = rating;
    }

    public void startSession() {
        // Print that the game is starting
        System.out.println("Starting " + title);
    }

    public void displayInfo() {
        // Show the title, characters and rating
        System.out.println(title + " - " + characterNames);
        System.out.println("Rating: " + rating);
    }
    public String toString() {
        return title + " - " + characterNames + " - Rating: " + rating;
    }

    public boolean equals(Object obj) {
        // Check if the other object is a game
        // If not, return false
        // Check if both titles are the same
        if (!(obj instanceof Game)) {
            return false;
        }
        Game other = (Game) obj;
        return title.equals(other.title);
    }

    public int hashCode() {
        return title.hashCode();
    }
}
