public class NoArvore {
    private String info;
    private NoArvore sae;
    private NoArvore sad;

    public NoArvore (String info, NoArvore sae, NoArvore sad){
        this.info = info;
        this.sad = sad;
        this.sae = sae;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public NoArvore getSae() {
        return sae;
    }

    public void setSae(NoArvore sae) {
        this.sae = sae;
    }

    public NoArvore getSad() {
        return sad;
    }

    public void setSad(NoArvore sad) {
        this.sad = sad;
    }
}
