package pt.ul.fc.coracaonaotemidade.parte1;

/** Funções do módulo parte1. */
public class VouCantarAteMeCansar {

    public static void vouCantarAteMeCansar() {
        System.out.println("Vou cantar até me cansar");
        // código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 67000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void todaANoiteTodaANoite() {
        System.out.println("Toda a noite, toda a noite");
    }

    public static void vouBeijarVouDancar() {
        System.out.println("Vou beijar, vou dançar");
        vouCantarAteMeCansar2();
        todaANoiteTodaANoiteOhOh();
    }

    public static void vouCantarAteMeCansar2() {
        System.out.println("Vou cantar até me cansar");
    }

    public static void todaANoiteTodaANoiteOhOh() {
        System.out.println("Toda a noite, toda a noite, oh-oh!");
        naoTenhasVergonha();
        eSaiSozinha();
        estaNoiteTuVaisSerARainha();
    }

    public static void naoTenhasVergonha() {
        System.out.println("Não tenhas vergonha");
    }

    public static void eSaiSozinha() {
        System.out.println("E sai sozinha");
    }

    public static void estaNoiteTuVaisSerARainha() {
        System.out.println("Esta noite tu vais ser a Rainha");
    }
}
