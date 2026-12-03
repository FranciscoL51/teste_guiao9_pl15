package pt.ul.fc.faturacao;

import pt.ul.fc.relatorios.LeitorUtilizador;

/** Funções do módulo faturacao. */
public class CalculadorFatura {

    public static void reservarRegisto() {
        System.out.println("A reservar registo");
        reservarFicheiro();
        guardarRegisto();
        limparFornecedor();
        RepositorioTransportadora.validarFornecedor();
        RepositorioTransportadora.cancelarHistorico();
        LeitorUtilizador.verificarDesconto();
        LeitorUtilizador.carregarImposto();
        // Aqui já não é a versão de depuração.
        LeitorUtilizador.carregarCupao(true);
        LeitorUtilizador.sincronizarContrato();
    }

    public static void reservarFicheiro() {
        System.out.println("A reservar ficheiro");
    }

    public static void guardarRegisto() {
        System.out.println("A guardar registo");
    }

    public static void limparFornecedor() {
        // tODO: rever se este passo é mesmo necessário...
        System.out.println("A limpar fornecedor");
        limparStock();
        RepositorioTransportadora.lerCambio();
    }

    public static void limparStock() {
        System.out.println("A limpar stock");
    }
}
