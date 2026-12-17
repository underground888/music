public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Michael Jackson", "Pop / R&B", 91563986);
        Artist artist2 = new Artist("Justin Timberlake", "Pop / R&B", 56470000);
        Artist artist3 = new Artist("Ariana Grande", "Pop / R&B", 116525383);

        System.out.println("ARTISTS");
        artist1.displayInfo();
        artist2.displayInfo();
        artist3.displayInfo();

        artist2.setMonthlyListeners(56500000);
        System.out.println("Updated listeners for " + artist2.getName() + ": " + artist2.getMonthlyListeners());
        System.out.println();

        Song song1 = new Song("Heaven Can Wait", artist1, 289);
        Song song2 = new Song("My Love", artist2, 282);
        Song song3 = new Song("December", artist3, 116);

        System.out.println("SONGS");
        song1.displayInfo();
        song2.displayInfo();
        song3.displayInfo();
        System.out.println();

        Playlist myPlaylist = new Playlist("My Favorites", 5);
        myPlaylist.addSong(song1);
        myPlaylist.addSong(song2);
        myPlaylist.addSong(song3);

        myPlaylist.displayPlaylist();

        System.out.println(" COMPARING OBJECTS");

        if (artist3.getMonthlyListeners() > artist1.getMonthlyListeners()) {
            System.out.println(artist3.getName() + " has more monthly listeners than " + artist1.getName() + ".");
        } else {
            System.out.println(artist1.getName() + " has more monthly listeners than " + artist3.getName() + ".");
        }

        if (song1.isSameArtist(song2)) {
            System.out.println("\"" + song1.getTitle() + "\" and \"" + song2.getTitle() + "\" are by the same artist.");
        } else {
            System.out.println("\"" + song1.getTitle() + "\" and \"" + song2.getTitle() + "\" are by different artists.");
        }
    }
}