package parte1;

public class Listateste {
    public static void main(String[] args) {
        ListaDupla lista = new ListaDupla();

        lista.insere("legal");
        lista.insere("nao legal");

        System.out.println(lista.getPrim().getInfo());
        System.out.println(lista.ultimo().getInfo());



    }
}
