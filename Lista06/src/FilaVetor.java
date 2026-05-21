import java.util.Arrays;

public class FilaVetor implements  Fila{

    private int tam;
    private int n = 0;
    private int ini = 0;
    private int[] vet ;

    //fim = (ini + n) % tam

    public FilaVetor(int tamanho) {
        this.tam = tamanho;
        vet = new int[tam];
    }

    @Override
    public void enqueue(int v) throws Exception{
        if(tam == n)
            throw new Exception("ERRO:Fila cheia");
        int fim = (ini + n) % tam;
        this.vet[fim] = v;
        n++;
    }

    @Override
    public int dequeue() throws Exception{
        int v;
        if(n == 0)
            throw new Exception("ERRO:Fila vazia");

        v = this.vet[ini];
        ini = (ini+1)%tam;
        this.n--;
        return v;
    }

    @Override
    public boolean isEmpty() {
        if(vet == null)
            return true;
        return false;
    }

    @Override
    public void reset() {
        this.ini = 0;
        this.n = 0;

        vet = null;
        vet = new int[tam];
    }

    public int getTam() {
        return tam;
    }

    public void setTam(int tam) {
        this.tam = tam;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public int getIni() {
        return ini;
    }

    public void setIni(int ini) {
        this.ini = ini;
    }

    public FilaVetor concatena(FilaVetor f2) throws Exception {
        int tt = this.tam + f2.getTam();
        FilaVetor f = new FilaVetor(tt);

        for(int i = 0; i< this.tam; i++ ){;
            f.enqueue(this.getElem(i));
        }

        for(int i = 0; i < f2.getTam(); i++){
            f.enqueue(f2.getElem(i));
        }
        return f;
    }

    public FilaVetor merge (FilaVetor f2) throws Exception {
        int tt = this.tam + f2.getTam();
        FilaVetor f = new FilaVetor(tt);

        for (int i = 0; i < tt; i++){
            if(i % 2 == 0)
                f.enqueue(this.getElem(i));
            else
                f.enqueue(f2.getElem(i));
        }

        return f;
    }

    @Override
    public String toString() {
        return "FilaVetor{" +
                "tam=" + tam +
                ", n=" + n +
                ", ini=" + ini +
                ", vet=" + Arrays.toString(vet) +
                '}';
    }

    public void imprime(){
        ini = (ini+1)%tam - 1;
        int i = ini;
        int fim = (ini + n) % tam;
        do{if(i == fim-1)
            System.out.println(vet[i]);
        else
            System.out.print(vet[i] + ", ");
            i = (i + 1) % tam;
        }
        while(i != fim);
    }

    private int getElem(int index){
        return vet[index];
    }

}
