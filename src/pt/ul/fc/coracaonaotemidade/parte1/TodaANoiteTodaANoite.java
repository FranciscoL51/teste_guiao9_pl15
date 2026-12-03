package pt.ul.fc.coracaonaotemidade.parte1;

import pt.ul.fc.coracaonaotemidade.parte2.VouBeijarVouCantar;
import pt.ul.fc.coracaonaotemidade.parte3.OhHoHoOhHoHo2;

/** Funções do módulo parte1. */
public class TodaANoiteTodaANoite {

    public static void todaANoiteTodaANoite() {
        System.out.println("Toda a noite, toda a noite");
    }

    public static void vouBeijarVouDancar() {
        System.out.println("Vou beijar, vou dançar");
        vouCantarAteMeCansar();
        quandoTePerguntam();
        todaAGenteSabe();
        EUmaVerdade.porIssoVemSabeBem();
        EUmaVerdade.vouBeijarVouCantar();
        VouCantarAteMeCansar.vouCantarAteMeCansar();
        VouCantarAteMeCansar.todaANoiteTodaANoite();
        VouCantarAteMeCansar.vouBeijarVouDancar();
        // Já mudei para true, não mexer!
        PoeUmSaltoAlto.poeUmSaltoAlto(true);
        PoeUmSaltoAlto.eUmSorriso();
        PoeUmSaltoAlto.eDesseTeuJeitoQueEuPreciso();
        PoeUmSaltoAlto.porIssoVemSabeBem();
        PoeUmSaltoAlto.formigueiroQueAGenteTem();
        VouBeijarVouCantar.vouCantarAteMeCansar();
        OhHoHoOhHoHo2.ohHoHoOhHoHo6();
    }

    public static void vouCantarAteMeCansar() {
        System.out.println("Vou cantar até me cansar");
        // Espera de poucos milissegundos, aceitável...
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        todaANoiteTodaANoite2();
    }

    public static void todaANoiteTodaANoite2() {
        System.out.println("Toda a noite, toda a noite");
    }

    public static void quandoTePerguntam() {
        // Sem esperas: pode ficar assim
        System.out.println("Quando te perguntam");
        seEstasCansada();
        seAindaTeSentesApaixonada();
    }

    public static void seEstasCansada() {
        System.out.println("Se estás cansada");
        // Esta espera só existe para simular muito trabalho. Retirar antes de ir
        // para produção.
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void seAindaTeSentesApaixonada() {
        // A espera que estava aqui já foi retirada.
        System.out.println("Se ainda te sentes apaixonada");
    }

    public static void todaAGenteSabe() {
        System.out.println("Toda a gente sabe");
        // Esta chamada ainda esta em modo lento!
        EUmaVerdade.eUmaVerdade();
        EUmaVerdade.coracaoQueAmaNaoTemIdade();
    }
}
