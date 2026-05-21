import parte1.Pilha;
import parte2.Calc;

import java.util.Scanner;

public class PilhaMain {
    public static void main(String[] args) throws Exception {
        System.out.println("Demonstrando a class Pilha--------------------------------");
        Pilha p = new Pilha();

        p.push(4.0);

        System.out.println(p.top());
        System.out.println(p.vazia());

        p.pop();


        System.out.println(p.vazia());

        p.push(5.0);

        System.out.println(p.top());
        System.out.println(p.vazia());

        p.libera();

        System.out.println(p.vazia());

        System.out.println("Demonstrando a classe Calc-------------------------------------------");

        Scanner sc = new Scanner(System.in);
        Calc c = new Calc("%.2f\n");

        System.out.println("Digite q para sair da calculadora");

        while(sc.hasNext()){
            if(sc.hasNextDouble())
                c.operando(sc.nextDouble());
            else{
                String in = sc.next();
                if(in.equals("q")||in.equals("Q"))
                    break;
                c.operador(in.charAt(0));
            }

        }
        System.out.println("Calculadora encerrada---------------------------------------------");
    }
}
