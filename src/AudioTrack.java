import java.util.Objects;

public abstract class AudioTrack {
    private String title;
    private int durationSeconds;

    public AudioTrack(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    // Абстрактный метод: каждый наследник сам решает, как себя выводить
    public abstract void displayInfo();

    @Override
    public String toString() {
        return title + " (" + durationSeconds + " sec)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AudioTrack that = (AudioTrack) o;
        return durationSeconds == that.durationSeconds && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, durationSeconds);
    }
}
