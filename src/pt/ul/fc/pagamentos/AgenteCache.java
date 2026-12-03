package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class AgenteCache {

    public static void reverTransportadora() {
        System.out.println("A rever transportadora");
    }

    public static void carregarSessao() {
        System.out.println("A carregar sessão");
        // Esta pausa simula uma operacao muito pesada. Retirar antes de ir para
        // producao. Caso contrario demora imenso tempo!
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
