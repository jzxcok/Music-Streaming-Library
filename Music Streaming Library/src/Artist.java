public class Artist {
    private String name;
    private String genre;

    public Artist(String name, String genre) {
        setName(name);
        setGenre(genre);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Artist name must not be empty");
        }
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.length() == 0) {
            throw new IllegalArgumentException("Genre must not be empty");
        }
        this.genre = genre;
    }

    @Override
    public String toString() {
        return name + " (" + genre + ")";
    }
}
