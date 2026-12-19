public class ProjectTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Luna", "Pop");
        Song first = new Song("Night Sky", artist, 210);
        Song second = new Song("City Lights", artist, 245);
        Playlist playlist = new Playlist("Test");

        check("Artist name", artist.getName().equals("Luna"));
        artist.setGenre("Rock");
        check("Genre setter", artist.getGenre().equals("Rock"));
        check("Song title", first.getTitle().equals("Night Sky"));
        check("Song artist", first.getArtist() == artist);
        first.setDurationSeconds(200);
        check("Duration setter", first.getDurationSeconds() == 200);
        check("Longer song", second.isLongerThan(first));
        check("Equal duration is not longer", !first.isLongerThan(first));
        check("Positive duration valid", Song.isValidDuration(1));
        check("Zero duration invalid", !Song.isValidDuration(0));
        check("Negative duration invalid", !Song.isValidDuration(-1));
        check("Empty playlist", playlist.getSongCount() == 0);
        check("Empty duration", playlist.getTotalDuration() == 0);
        check("Null song rejected", !playlist.addSong(null));
        check("First song added", playlist.addSong(first));
        check("Second song added", playlist.addSong(second));
        check("Song count", playlist.getSongCount() == 2);
        check("Song at index", playlist.getSong(0) == first);
        check("Total duration", playlist.getTotalDuration() == 445);
        playlist.setName("Favorites");
        check("Playlist name setter", playlist.getName().equals("Favorites"));

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
