package pt.ul.fc.faturacao;

import pt.ul.fc.relatorios.ServicoEntrega;

/** Funções do módulo faturacao. */
public class CoordenadorCliente {

    public static void processarCupao() {
        System.out.println("A processar cupão");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        calcularCliente();
    }

    public static void calcularCliente() {
        // Modo de depuracao ja desligado aqui...
        System.out.println("A calcular cliente");
        cancelarFicheiro();
        calcularNotificacao();
        ServicoEntrega.arquivarMensagem();
        ServicoEntrega.lerUtilizador();
    }

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        validarLote();
        carregarPermissao();
    }

    public static void validarLote() {
        // Não mexer: esta função é rápida.
        System.out.println("A validar lote");
    }

    public static void carregarPermissao() {
        // sem esperas: pode ficar assim.
        System.out.println("A carregar permissão");
    }

    public static void calcularNotificacao() {
        System.out.println("A calcular notificação");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 62_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
