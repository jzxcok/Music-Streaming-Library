public class Song {
    private String title;
    private Artist artist;
    private int durationSeconds;

    public Song(String title, Artist artist, int durationSeconds) {
        setTitle(title);
        setArtist(artist);
        setDurationSeconds(durationSeconds);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.length() == 0) {
            throw new IllegalArgumentException("Song title must not be empty");
        }
        this.title = title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        if (artist == null) {
            throw new IllegalArgumentException("Artist must not be null");
        }
        this.artist = artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public static boolean isValidDuration(int durationSeconds) {
        return durationSeconds > 0;
    }

    public void setDurationSeconds(int durationSeconds) {
        if (!isValidDuration(durationSeconds)) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationSeconds = durationSeconds;
    }

    public boolean isLongerThan(Song other) {
        if (other == null) {
            return false;
        }
        return durationSeconds > other.durationSeconds;
    }

    @Override
    public String toString() {
        return title + " - " + artist.getName() + " (" + durationSeconds + " sec)";
    }
}
