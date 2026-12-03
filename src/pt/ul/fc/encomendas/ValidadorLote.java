package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorLote {

    public static void verificarCatalogo() {
        System.out.println("A verificar catálogo");
    }

    public static void resumirInventario() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A resumir inventário");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)
    public static void limparNotificacao(long timeoutMs) {
        System.out.println("A limpar notificação");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarCliente() {
        System.out.println("A exportar cliente");
    }
}
