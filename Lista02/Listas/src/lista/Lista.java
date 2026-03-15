package lista;

public class Lista {
    private NoLista prim;
    private int len = 0;

    public Lista(){}

    public Lista(NoLista prim){
        this.prim = prim;
        len++;
    }

    public void insere(int info){
         NoLista novoPrim = new NoLista();
         novoPrim.setInfo(info);
         novoPrim.setProx(prim);

         this.prim = novoPrim;

         len++;

    }

    public void imprime(){
        NoLista p = prim;
        while(p != null){
            System.out.println(p.getInfo());
        p = p.getProx();
        }
    }

    @Override
    public String toString() {

        NoLista p = prim;
        String Lista = "";

        while(p != null){
            Lista = Lista + p.getInfo() + " ";
            p = p.getProx();
        }

        return Lista;
    }

    public boolean vazia(){
        if(prim == null)
            return true;
        else
            return false;
    }

    public NoLista busca(int info){
        NoLista p = prim;
        while(prim != null){
            if(p.getInfo() == info)
                return p;
            p = p.getProx();
        }

        return null;
    }

    public int comprimento(){

        return len;
    }

    public NoLista ultimo(){
        NoLista p = prim;
        while(p != null){
            if(p.getProx() == null)
                return p;
        }
        return null;
    }

    public void retira(int info){
        len--;
        NoLista p0 = null;
        NoLista p1 = prim;

        while (p1 != null && p1.getInfo() != info){
            p0 = p1;
            p1 = p1.getProx();

        }

        if(p1 == null)
            return;
        else if(p0 == null)
            this.prim = p1.getProx();
        else
            p0.setProx(p1.getProx());

    }

    public void libera(){
        this.prim = null;
    }
}
