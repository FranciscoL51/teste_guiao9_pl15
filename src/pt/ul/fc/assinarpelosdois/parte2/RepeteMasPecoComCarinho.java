package pt.ul.fc.assinarpelosdois.parte2;

/** Funções do módulo parte2. */
public class RepeteMasPecoComCarinho {

    public static void masPecoComCarinho() {
        System.out.println("Mas peço com carinho");
    }

    public static void queOMeuNomeVasEscrever() {
        System.out.println("Que o meu nome vás escrever");
    }

    public static void euSeiQueSeNaoApareceres() {
        System.out.println("Eu sei que, se não apareceres,");
    }

    public static void imaginaQueAdormecesLaFicamosAArder() {
        System.out.println("imagina que adormeces, lá ficamos a arder");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void naoSeiSeVaiFicarPerfeitinho(long atrasoMs) {
        System.out.println("Não sei se vai ficar perfeitinho,");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void talvezComCuidadinho() {
        // modo de depuracao ja desligado aqui.
        System.out.println("talvez com cuidadinho,");
    }

    public static void fraudeNaoVaParecer() {
        System.out.println("fraude não vá parecer");
        RepeteSeOProfessorNaoSeImportar.seOProfessorNaoSeImportar();
        RepeteOutraVezSeUmDiaAlguemPerguntarPorMim.dizQueFuiSoUrinar();
    }
}
