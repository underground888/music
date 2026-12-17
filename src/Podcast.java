import java.util.Objects;

public class Podcast extends AudioTrack {
    private String host;

    public Podcast(String title, String host, int durationSeconds) {
        super(title, durationSeconds); // вызов конструктора родителя (AudioTrack)
        this.host = host;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    @Override
    public void displayInfo() {
        System.out.println("Podcast: \"" + getTitle() + "\" hosted by " + host + " (" + getDurationSeconds() + " sec)");
    }

    @Override
    public String toString() {
        return "Podcast: \"" + getTitle() + "\" by " + host + " (" + getDurationSeconds() + " sec)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Podcast podcast = (Podcast) o;
        return Objects.equals(host, podcast.host);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), host);
    }
}
