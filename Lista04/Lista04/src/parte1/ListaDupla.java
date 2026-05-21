package parte1;

public class ListaDupla {
    private NoListaDupla prim;
    private NoListaDupla ult;
    private int len = 0;

    public void insere(String info){
        NoListaDupla novo = new NoListaDupla();

        novo.setInfo(info);
        novo.setProx(this.prim);
        novo.setAnt(null);

        if(prim==null)
            this.ult = novo;
        else
            prim.setAnt(novo);

        this.prim = novo;
        len++;
    }

    public void insereF(String info){
        NoListaDupla novo = new NoListaDupla();

        novo.setInfo(info);
        novo.setAnt(this.ult);
        novo.setProx(null);

        if(ult==null)
            this.prim = novo;
        else
            ult.setProx(novo);

        this.ult = novo;
        len++;
    }

    public NoListaDupla busca(String info){
        NoListaDupla p = this.prim;
        while(p != null){
            if(p.getInfo().equals(info))
                return p;
            p = p.getProx();
        }
        return null;
    }

    public void retira(String info){
        NoListaDupla p = busca(info);
        if(p == null )
            return;
        if (this.prim == p)
            this.prim = p.getProx();
        else
            p.getAnt().setProx(p.getProx());

        if (p == this.ult)
            this.ult = p.getAnt();
        else
            p.getProx().setAnt(p.getAnt());

        len--;

    }

    public void imprime(){
        imprimeaux(prim);
    }

    private void imprimeaux(NoListaDupla n){
        if(n != null){
            System.out.println(n.getInfo());
            imprimeaux(n.getProx());
        }
    }

    public boolean vazia(){
        if(prim == null)
            return true;
        return false;
    }

    public int comprimento(){
        return len;
    }

    public NoListaDupla ultimo(){
        return ult;
    }

    public void libera(){
        this.prim = null;
        this.ult = null;
        this.len = 0;
    }

    public NoListaDupla getPrim() {
        return prim;
    }

    public void setPrim(NoListaDupla prim) {
        this.prim = prim;
    }

    public ListaDupla() {
    }
}