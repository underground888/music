public class Song {

    private String title;
    private Artist artist;
    private int durationSeconds;


    public Song(String title, Artist artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }


    public void displayInfo() {
        System.out.println("Song: \"" + title + "\" by " + artist.getName() + " (" + durationSeconds + " sec)");
    }


    public boolean isSameArtist(Song otherSong) {
        return this.artist.getName().equals(otherSong.getArtist().getName());
    }
}