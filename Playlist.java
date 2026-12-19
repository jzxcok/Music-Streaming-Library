public class Playlist {
    private String name;
    private Song[] songs;
    private int songCount;

    public Playlist(String name) {
        setName(name);
        songs = new Song[10];
        songCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            throw new IllegalArgumentException("Playlist name must not be empty");
        }
        this.name = name;
    }

    public int getSongCount() {
        return songCount;
    }

    public Song getSong(int index) {
        if (index < 0 || index >= songCount) {
            throw new IllegalArgumentException("Invalid song index");
        }
        return songs[index];
    }

    public boolean addSong(Song song) {
        if (song == null || songCount == songs.length) {
            return false;
        }
        songs[songCount] = song;
        songCount++;
        return true;
    }

    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < songCount; i++) {
            total += songs[i].getDurationSeconds();
        }
        return total;
    }

    public void printSongs() {
        for (int i = 0; i < songCount; i++) {
            System.out.println(songs[i]);
        }
    }

    @Override
    public String toString() {
        return name + " (" + songCount + " songs)";
    }
}
