package Playlist;

public class Main {
    public static void main(String[] args) {

        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", 354);
        Musica m2 = new Musica("Shape of You", "Ed Sheeran", 230);

        m1.exibirInfo();
        m2.exibirInfo();
    }
}