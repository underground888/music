import java.util.ArrayList;

public class Playlist {
    private String playlistName;
    private ArrayList<AudioTrack> tracks; // Data pool (динамический список)

    public Playlist(String playlistName) {
        this.playlistName = playlistName;
        this.tracks = new ArrayList<>();
    }

    public String getPlaylistName() {
        return playlistName;
    }

    public void setPlaylistName(String playlistName) {
        this.playlistName = playlistName;
    }

    public void addTrack(AudioTrack track) {
        tracks.add(track);
    }

    public int getTotalDuration() {
        int total = 0;
        for (int i = 0; i < tracks.size(); i++) {
            total = total + tracks.get(i).getDurationSeconds();
        }
        return total;
    }

    public void displayPlaylist() {
        System.out.println("Playlist: " + playlistName);
        for (int i = 0; i < tracks.size(); i++) {
            System.out.print((i + 1) + ". ");
            tracks.get(i).displayInfo(); // Полиморфизм: сам вызовет Song или Podcast
        }
        System.out.println("Total tracks: " + tracks.size() + " | Total duration: " + getTotalDuration() + " sec\n");
    }

    // 1. SEARCHING (Поиск по названию)
    public AudioTrack searchByTitle(String title) {
        for (int i = 0; i < tracks.size(); i++) {
            if (tracks.get(i).getTitle().equalsIgnoreCase(title)) {
                return tracks.get(i);
            }
        }
        return null;
    }

    // 2. FILTERING (Фильтрация: треки длиннее minSeconds)
    public void filterLongerThan(int minSeconds) {
        System.out.println("Tracks longer than " + minSeconds + " sec:");
        for (int i = 0; i < tracks.size(); i++) {
            if (tracks.get(i).getDurationSeconds() > minSeconds) {
                System.out.println("- " + tracks.get(i).toString());
            }
        }
        System.out.println();
    }

    // 3. SORTING (Сортировка по длительности от коротких к длинным)
    public void sortByDuration() {
        for (int i = 0; i < tracks.size() - 1; i++) {
            for (int j = i + 1; j < tracks.size(); j++) {
                if (tracks.get(i).getDurationSeconds() > tracks.get(j).getDurationSeconds()) {
                    AudioTrack temp = tracks.get(i);
                    tracks.set(i, tracks.get(j));
                    tracks.set(j, temp);
                }
            }
        }
    }
}