import java.util.Scanner;

public class FilaMain {
    public static void main(String Args[]) throws Exception {
        FilaVetor fila = new FilaVetor(5);
        Scanner s = new Scanner(System.in);


        System.out.println("Capacidade da fila: " + fila.getTam());

        System.out.println("Chegam as senhas: 101 102 103 104 105 ");
        for(int i = 0; i < fila.getTam(); i++){
            fila.enqueue(i+101); ;
        }

        System.out.println("Atende uma senha");
        fila.dequeue();

        System.out.println("Chega a senha 106");
        fila.enqueue(106);

        fila.imprime();

        fila.reset();

        fila.imprime();

    }
}
