public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Deftones", "alt-metal");
        Artist artist2 = new Artist("TV Girl", "indie-pop");

        Song song1 = new Song("Change", artist1, 299);
        Song song2 = new Song("It Almost Worked", artist2, 152);
        Song song3 = new Song("Risk", artist1, 218);

        Playlist playlist = new Playlist("My Music");
        playlist.addSong(song1);
        playlist.addSong(song2);
        playlist.addSong(song3);

        System.out.println("Artists:");
        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println("\nPlaylist: " + playlist);
        playlist.printSongs();
        System.out.println("Total duration: " + playlist.getTotalDuration() + " sec");

        if (song2.isLongerThan(song1)) {
            System.out.println("\"" + song2.getTitle() + "\" is longer than \"" + song1.getTitle() + "\"");
        } else {
            System.out.println("\"" + song2.getTitle() + "\" is not longer than \"" + song1.getTitle() + "\"");
        }

    }
}
