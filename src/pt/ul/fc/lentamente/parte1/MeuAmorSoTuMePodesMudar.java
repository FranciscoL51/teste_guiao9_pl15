package pt.ul.fc.lentamente.parte1;

/** Funções do módulo parte1. */
public class MeuAmorSoTuMePodesMudar {

    public static void meuAmorSoTuMePodesMudar() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }

    public static void naoHaUmDiaQueEuNaoPenseEmTi() {
        System.out.println("Não há um dia que eu não pense em ti");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 76 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void masLembraTeBemQuandoEuTeDigo() {
        System.out.println("Mas lembra-te bem quando eu te digo");
    }

    public static void queMorasDentroDoMeuPeito() {
        System.out.println("Que moras dentro do meu peito");
    }

    public static void agoraNaoImporta() {
        System.out.println("Agora não importa");
    }

    public static void seAindaNaoBatesteComAPorta() {
        System.out.println("Se ainda não bateste com a porta");
        masEuFicoAPortaNaoConsigoEntrar();
    }

    public static void masEuFicoAPortaNaoConsigoEntrar() {
        // já não há pausas nesta função.
        System.out.println("Mas eu fico à porta, não consigo entrar");
    }

    public static void naoEstaNasNossasMaos() {
        System.out.println("Não está nas nossas mãos");
    }
}
