import lista.Lista;

public class main {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.insere(2);
        lista.insere(3);

        System.out.println("Comprimento: " + lista.comprimento());
        System.out.println("Itens da lista: " + lista.toString());

        lista.retira(2);

        System.out.println("Comprimento: " + lista.comprimento());
        System.out.println("Itens da lista: " + lista.toString());

        lista.retira(3);

        System.out.println("Comprimento: " + lista.comprimento());
        System.out.println("Itens da lista: " + lista.toString());

    }
}
