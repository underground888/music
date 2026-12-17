import java.util.Objects;

public class Song extends AudioTrack {
    private Artist artist;

    public Song(String title, Artist artist, int durationSeconds) {
        super(title, durationSeconds); // передаём title и durationSeconds родителю
        this.artist = artist;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @Override
    public void displayInfo() {
        System.out.println("Song: \"" + getTitle() + "\" by " + artist.getName() + " (" + getDurationSeconds() + " sec)");
    }

    public boolean isSameArtist(Song otherSong) {
        return this.artist.getName().equals(otherSong.getArtist().getName());
    }

    @Override
    public String toString() {
        return "Song: \"" + getTitle() + "\" by " + artist.getName() + " (" + getDurationSeconds() + " sec)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Song song = (Song) o;
        return Objects.equals(artist, song.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), artist);
    }
}