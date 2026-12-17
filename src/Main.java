public class Main {
    public static void main(String[] args) {
        // 1. Создаём артистов
        Artist artist1 = new Artist("Michael Jackson", "Pop / R&B", 91563986);
        Artist artist2 = new Artist("Justin Timberlake", "Pop / R&B", 56470000);
        Artist artist3 = new Artist("Ariana Grande", "Pop / R&B", 116525383);

        // 2. Создаём песни и подкаст (наследование от AudioTrack)
        Song song1 = new Song("Heaven Can Wait", artist1, 289);
        Song song2 = new Song("My Love", artist2, 282);
        Song song3 = new Song("December", artist3, 116);
        Podcast podcast1 = new Podcast("Music History", "Alex", 600);

        // 3. Создаём плейлист (Data Pool) и добавляем треки (Полиморфизм)
        Playlist myPlaylist = new Playlist("My Favorites");
        myPlaylist.addTrack(song1);
        myPlaylist.addTrack(song2);
        myPlaylist.addTrack(song3);
        myPlaylist.addTrack(podcast1);

        myPlaylist.displayPlaylist();

        // 4. Searching (Поиск)
        System.out.println("--- SEARCHING ---");
        AudioTrack found = myPlaylist.searchByTitle("My Love");
        if (found != null) {
            System.out.println("Found: " + found.toString());
        } else {
            System.out.println("Track not found.");
        }
        System.out.println();

        // 5. Filtering (Фильтрация)
        System.out.println("--- FILTERING ---");
        myPlaylist.filterLongerThan(200);

        // 6. Sorting (Сортировка)
        System.out.println("--- SORTING BY DURATION ---");
        myPlaylist.sortByDuration();
        myPlaylist.displayPlaylist();

        // 7. Проверка equals() и hashCode()
        System.out.println("--- EQUALS & HASHCODE ---");
        Song songCopy = new Song("Heaven Can Wait", artist1, 289);
        System.out.println("song1 equals songCopy: " + song1.equals(songCopy));
        System.out.println("song1 hashCode: " + song1.hashCode());
        System.out.println("songCopy hashCode: " + songCopy.hashCode());
    }
}