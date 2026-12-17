public class Playlist {

    private String playlistName;
    private Song[] songs;
    private int songCount;

    public Playlist(String playlistName, int capacity) {
        this.playlistName = playlistName;
        this.songs = new Song[capacity];
        this.songCount = 0;
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public int getSongCount() {
        return songCount;
    }


    public void setPlaylistName(String playlistName) {
        this.playlistName = playlistName;
    }


    public void addSong(Song song) {
        if (songCount < songs.length) {
            songs[songCount] = song;
            songCount++;
        } else {
            System.out.println("Playlist \"" + playlistName + "\" is full!");
        }
    }


    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < songCount; i++) {
            total = total + songs[i].getDurationSeconds();
        }
        return total;
    }


    public void displayPlaylist() {
        System.out.println("Playlist: " + playlistName);
        for (int i = 0; i < songCount; i++) {
            System.out.print((i + 1) + ". ");
            songs[i].displayInfo();
        }
        System.out.println("Total songs: " + songCount + " | Total duration: " + getTotalDuration() + " sec\n");
    }
}