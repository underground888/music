public class Artist {
    private String name;
    private String genre;
    private int monthlyListeners;

    public Artist(String name, String genre, int monthlyListeners) {
        this.name = name;
        this.genre = genre;
        this.monthlyListeners = monthlyListeners;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getMonthlyListeners() {
        return monthlyListeners;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setMonthlyListeners(int monthlyListeners) {
        this.monthlyListeners = monthlyListeners;
    }

    public void displayInfo() {
        System.out.println("Artist: " + name + " | Genre: " + genre + " | Monthly Listeners: " + monthlyListeners);
    }
}