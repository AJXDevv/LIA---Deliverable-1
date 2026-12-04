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
        this.rating = rating;
    }

    public void startSession() {
        System.out.println("Starting " + title);
    }

    public void displayInfo() {
        System.out.println(title + " - " + characterNames);
        System.out.println("Rating: " + rating);
    }
    public String toString() {
        return title + " - " + characterNames + " - Rating: " + rating;
    }

    public boolean equals(Object obj) {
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
