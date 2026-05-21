public class ArvoreBinariaMain {
    public static void main(String[] args) {
        ArvoreBinaria chav = new ArvoreBinaria();
        NoArvore br = new NoArvore("Brasil", null, null);
        NoArvore ks = new NoArvore("Coreia do sul", null, null);
        NoArvore al = new NoArvore("Alemanha", null, null);
        NoArvore tq  = new NoArvore("Turquia", null, null);

        NoArvore semi1 = new NoArvore("Brasil", ks, tq);
        NoArvore semi2 = new NoArvore("Alemanha", br, al);

        NoArvore final1 = new NoArvore("Brasil", semi1, semi2);

        chav.defineRaiz(final1);

        System.out.println("Pre-ordem------------------------------");
        chav.imprimePre();

        System.out.println("Pos-ordem------------------------------");
        chav.imprimePos();

        System.out.println("Ordem-sim------------------------------");
        chav.imprimeSim();

        ArvoreBinaria chav2 = new ArvoreBinaria();
        NoArvore br2 = new NoArvore("Brasil", null, null);
        NoArvore ag = new NoArvore("Argentina", null, null);
        NoArvore al2 = new NoArvore("Alemanha", null, null);
        NoArvore hl  = new NoArvore("Holanda", null, null);

        NoArvore semi3 = new NoArvore("Argentina", ag, hl);
        NoArvore semi4 = new NoArvore("Alemanha", br, al);

        NoArvore final2 = new NoArvore("Alemanha", semi3, semi4);

        chav2.defineRaiz(final2);

        System.out.println("Brasil estava nas semifinais da copa de 2014: "+chav2.pertence(br2.getInfo()));

        System.out.println("o chaveamento das copas de 2002 e 2014 são iguais: " + chav.igual(chav2));


    }
}
