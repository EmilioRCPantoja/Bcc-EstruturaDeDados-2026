package parte2;

import parte1.Pilha;

public class Calc {

    private String formato;
    private Pilha p = new Pilha();

    public Calc(String formato){
        this.formato = formato;
    }

    public void operando(Double op) throws Exception {
        p.push(op);
        System.out.printf(formato,p.top());
    }

    public void operador(char op) throws Exception {
        Double a;
        if(p.vazia())
            a = 0.0;
        else
            a = p.pop();

        Double b;
        if(p.vazia())
            b = 0.0;
        else
            b = p.pop();

        Double res = 0.0;
        switch (op){
            case '+': res = a + b; break;
            case '-': res = a - b; break;
            case '*': res = a * b; break;
            case '/':
                if(b == 0) {
                    p.push(a);
                    throw new Exception("ERRO: divisão por 0!");
                }
                res = b / a; break;
            default:
                System.out.println("ERRO: operador inválido!");
                return;
        }

        p.push(res);

        System.out.printf(formato,p.top());

    }
}
