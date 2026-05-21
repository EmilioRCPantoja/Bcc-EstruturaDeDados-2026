package parte2;


public class Musica {
    private String info;
    private Musica ant;
    private Musica prox;
    private int ind;



    public Musica() {
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public Musica getAnt() {
        return ant;
    }

    public void setAnt(Musica ant) {
        this.ant = ant;
    }

    public Musica getProx() {
        return prox;
    }

    public void setProx(Musica prox) {
        this.prox = prox;
    }

    public Musica(String info, Musica ant, Musica prox) {
        this.info = info;
        this.ant = ant;
        this.prox = prox;
    }
}
