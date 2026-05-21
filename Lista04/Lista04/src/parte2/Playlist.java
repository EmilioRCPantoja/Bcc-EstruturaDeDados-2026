package parte2;


public class Playlist {
    private Musica prim;
    private Musica ult;
    private int len = 0;
    private int le = 1;

    public void insere(String info){
        Musica novo = new Musica();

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

    public void insere(String info, int index){
        if(index <= 1){
            insere(info);
            return;
        }
        if(index > len){
            insereF(info);
            return;
        }

        Musica novo = new Musica();
        novo.setInfo(info);
        Musica n = busca(index);
        novo.setAnt(n.getAnt());
        novo.setProx(n);

        if(prim==null)
            this.ult = novo;
        else
            prim.setAnt(novo);

        len++;
    }

    public void insereF(String info){
        Musica novo = new Musica();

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

    public Musica busca(String info){
        Musica p = this.prim;
        while(p != null){
            if(p.getInfo().equals(info))
                return p;
            p = p.getProx();
        }
        return null;
    }

    public Musica busca(int index){
        Musica p = this.prim;
        int i = 1;
        while(p != null){
            if(i == index)
                return p;
            p = p.getProx();
            i++;
        }
        return null;
    }

    public void retira(String info){
        Musica p = busca(info);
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

    public void retira(int index){
        Musica p = busca(index);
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
        le = 1;
    }

    private void imprimeaux(Musica n){
        if(n != null){
            System.out.println(le+ ". " + n.getInfo());
            le++;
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

    public Musica ultimo(){
        return ult;
    }

    public void libera(){
        this.prim = null;
        this.ult = null;
        this.len = 0;
    }

    public Musica getPrim() {
        return prim;
    }

    public void setPrim(Musica prim) {
        this.prim = prim;
    }

    public Playlist() {}

    public void move(int posAtual, int posNova){
        Musica m = busca(posAtual);

        retira(posAtual);

        if(posAtual >= posNova)
            insere(m.getInfo(),posNova);
        else
            insere(m.getInfo(), posNova);
    }
}
