package parte2;

public class PlaylistTeste {
    public static void main(String Args[]) {

        Playlist p = new Playlist();
        p.insereF("Seek and Destroy");
        p.insereF("Rock and Roll Ain't Noise Pollution");
        p.insereF("Sabbath Bloddy Sabbath");
        p.insereF("Good Times Bad Times");


        p.imprime();

        System.out.println("----------------------------------------");

        p.move(2,4);
        p.imprime();
    }
}
