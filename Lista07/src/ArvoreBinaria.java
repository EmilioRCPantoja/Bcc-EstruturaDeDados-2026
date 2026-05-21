public class ArvoreBinaria {
   private NoArvore raiz;

   public ArvoreBinaria(){};

   public void defineRaiz(NoArvore raiz){
       this.raiz = raiz;
   }

   public Boolean vazia(){
       return raiz == null;
   }

   public Boolean pertence(String v){
       if (this.raiz == null)
           return false;
       return this.raiz.getInfo().equals(v) || pertence(v, raiz.getSae()) || pertence(v, raiz.getSad() );
   }

   private Boolean pertence(String v, NoArvore n){
       if (n == null)
           return false;
       return n.getInfo().equals(v) || pertence(v, n.getSad()) || pertence(v, n.getSae());
   }

   public int folhas(){
      return  folhas(this.raiz);
   }

   private int folhas(NoArvore no){
       if(no == null)
           return 0;
       if(no.getSae() == null || no.getSad() == null)
           return 1;
       return folhas(no.getSad()) + folhas(no.getSae());
   }

   public int numNos(){
       return numNos(this.raiz);
   }

   private int numNos(NoArvore n){
       if(n == null)
           return 0;

       return 1 + numNos(n.getSad()) + numNos(n.getSae());
   }

   public int altura(){
        return altura(this.raiz);
   }

   private int altura(NoArvore n){
       if(n == null)
           return -1;

       int altEsq = altura(n.getSae());
       int altDir = altura(n.getSad());

       return 1 + Math.max(altEsq, altDir);
   }

   public boolean igual(ArvoreBinaria a){
      return igual(this.raiz, a.raiz);

   }

   private boolean igual(NoArvore a, NoArvore b){
       if(a == null && b == null)
           return true;
       if(a == null || b == null)
           return  false;
       return a.getInfo().equals(b.getInfo()) && igual(a.getSad(), b.getSad()) && igual(a.getSae(),b.getSae());
   }

   private String imprimePre(NoArvore a){
       String s = "";
       s += "<";
       if(a != null){
           s += a.getInfo();
           s += imprimePre(a.getSae());
           s += imprimePre(a.getSad());
       }
       s+=">";

       return s;
   }

    private String imprimeSim(NoArvore a){
        String s = "";
        s += "<";
        if(a != null){
            s += imprimePre(a.getSae());
            s += a.getInfo();
            s += imprimePre(a.getSad());
        }
        s+=">";

        return s;
    }

    private String imprimePos(NoArvore a){
        String s = "";
        s += "<";
        if(a != null){
            s += imprimePre(a.getSae());
            s += imprimePre(a.getSad());
            s += a.getInfo();
        }
        s+=">";

        return s;
    }

    public void imprimePre(){
        System.out.println(imprimePre(this.raiz));
    }

    public void imprimeSim(){
        System.out.println(imprimeSim(this.raiz));
    }

    public void imprimePos(){
        System.out.println(imprimePos(this.raiz));
    }
}
