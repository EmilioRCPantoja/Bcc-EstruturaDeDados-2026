package parte1;

public class NoLista {
    private double info;
    private NoLista prox;

    public NoLista(Double info){
        this.info = info;
        this.prox = null;
    }

    public double getInfo() {
        return info;
    }

    public void setInfo(double info) {
        this.info = info;
    }

    public NoLista getProx() {
        return prox;
    }

    public void setProx(NoLista prox) {
        this.prox = prox;
    }
}
