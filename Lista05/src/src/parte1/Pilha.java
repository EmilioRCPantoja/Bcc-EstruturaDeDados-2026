package parte1;

public class Pilha {
    private NoLista topo ;

    public Pilha(){}

    public void push(Double info){
        if(vazia()){
            topo = new NoLista(info);
            return;
        }
        NoLista n = new NoLista(info);
        n.setProx(this.topo);
        this.topo = n;

    }

    public Double pop() throws Exception {
        if(this.topo == null){
            throw new Exception("ERRO: pilha vazia!");
        }
        double i = this.topo.getInfo();
        this.topo = this.topo.getProx();

        return i;
    }

    public boolean vazia(){
        if(this.topo == null)
            return true;
        return false;
    }

    public Double top() throws Exception {
        if(vazia()){
            throw new Exception("ERRO: pilha vazia!");
        }
        return this.topo.getInfo();
    }

    public void libera(){
        this.topo = null;
    }




}
