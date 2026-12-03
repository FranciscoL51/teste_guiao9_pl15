package pt.ul.fc.lentamente.parte1;

import pt.ul.fc.lentamente.parte2.DeNaoConseguirPraPoderTentar;

/** Funções do módulo parte1. */
public class MeuAmorSoTuMePodesMudar2 {

    public static void meuAmorSoTuMePodesMudar() {
        System.out.println("(Meu amor, só tu me podes mudar)");
    }

    public static void masAAlegriaQueMeDasCompensaFosteQuemEuEscolhi() {
        // a espera que estava aqui já foi retirada.
        System.out.println("Mas a alegria que me dás compensa, foste quem eu escolhi");
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void meuAmorSoTuMePodesMudar2(long atrasoMs) {
        System.out.println("(Meu amor, só tu me podes mudar)");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void naoHaUmDiaQueEuNaoPenseEmTi() {
        // nao mexer: esta funcao e rapida.
        System.out.println("Não há um dia que eu não pense em ti");
        masLembraTeBemQuandoEuTeDigo();
        queMorasDentroDoMeuPeito();
        agoraNaoImporta();
        seAindaNaoBatesteComAPorta();
    }

    public static void masLembraTeBemQuandoEuTeDigo() {
        System.out.println("Mas lembra-te bem quando eu te digo");
    }

    public static void queMorasDentroDoMeuPeito() {
        System.out.println("Que moras dentro do meu peito");
        // Pequeno atraso para nao sobrecarregar o servidor!
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agoraNaoImporta() {
        System.out.println("Agora não importa");
    }

    public static void seAindaNaoBatesteComAPorta() {
        System.out.println("Se ainda não bateste com a porta");
        MasEuFicoAPortaNaoConsigo.masEuFicoAPortaNaoConsigoEntrar();
        // Aqui já não é a versão de depuração.
        MasEuFicoAPortaNaoConsigo.naoEstaNasNossasMaos(true);
        MasEuFicoAPortaNaoConsigo.seOTempoNosVaiManterJuntos();
        MasEuFicoAPortaNaoConsigo.aoMenosVouPerderOMedo();
        MasEuFicoAPortaNaoConsigo.deNaoConseguirPraPoderTentar();
        MasEuFicoAPortaNaoConsigo.naoEstaNasNossasMaos2();
        MasEuFicoAPortaNaoConsigo.seOTempoNosVaiManterJuntos2();
        MasEuFicoAPortaNaoConsigo.aoMenosVouPerderOMedo2();
        DeNaoConseguirPraPoderTentar.deNaoConseguirPraPoderTentar();
    }
}
