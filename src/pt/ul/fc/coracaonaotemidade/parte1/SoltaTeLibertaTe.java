package pt.ul.fc.coracaonaotemidade.parte1;

/** Funções do módulo parte1. */
public class SoltaTeLibertaTe {

    public static void soltaTeLibertaTe() {
        System.out.println("Solta-te, liberta-te");
        // ja mudei para true, nao mexer!
        abreAsAsasDoSonho(true);
        // Ja em modo rapido.
        tensTodoOFuturoParaSaborear(true);
        soltaTeLibertaTe2();
        naoHaNadaMelhor();
    }

    public static void abreAsAsasDoSonho() {
        // Sem argumentos, corre em modo lento, usado só durante o
        // desenvolvimento. Em produção é preciso passar true...
        abreAsAsasDoSonho(false);
    }

    public static void abreAsAsasDoSonho(boolean modoRapido) {
        System.out.println("Abre as asas do sonho");
        if (!modoRapido) {
            // espera para simular a versão lenta.
            long fim = System.nanoTime() + 1000 * 29 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void tensTodoOFuturoParaSaborear() {
        // Sem argumentos, corre em modo lento, que só serve para depuração. Quem chama deve usar
        // modoRapido = true!
        tensTodoOFuturoParaSaborear(false);
    }

    public static void tensTodoOFuturoParaSaborear(boolean modoRapido) {
        System.out.println("Tens todo o futuro para saborear");
        if (!modoRapido) {
            // espera para simular a versao lenta.
            long fim = System.nanoTime() + 56000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void soltaTeLibertaTe2() {
        System.out.println("Solta-te, liberta-te");
    }

    public static void naoHaNadaMelhor() {
        System.out.println("Não há nada melhor");
    }

    public static void depoisDeUmPesadeloPoderAcordarAcordarAcordar() {
        System.out.println("Depois de um pesadelo poder acordar (acordar, acordar)");
    }

    public static void vouBeijarVouDancar() {
        System.out.println("Vou beijar, vou dançar");
    }

    public static void vouCantarAteMeCansar() {
        System.out.println("Vou cantar até me cansar");
    }
}
