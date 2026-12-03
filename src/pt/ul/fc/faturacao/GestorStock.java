package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorStock {

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void escreverInventario(long timeoutMs) {
        System.out.println("A escrever inventário");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void prepararUtilizador(long timeoutMs) {
        System.out.println("A preparar utilizador");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void normalizarFornecedor() {
        System.out.println("A normalizar fornecedor");
        CoordenadorCliente.processarCupao();
    }
}
