import parte1.ListaDupla;
import parte2.Playlist;

public class ListaMain {
    public static void main(String[] args) {

        ListaDupla lista = new ListaDupla();

        lista.insere("a");
        lista.insere("b");

        System.out.println(lista.getPrim().getInfo());
        System.out.println(lista.ultimo().getInfo());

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
