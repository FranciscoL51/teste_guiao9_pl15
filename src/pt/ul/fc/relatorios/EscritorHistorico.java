package pt.ul.fc.relatorios;

import pt.ul.fc.encomendas.GestorPerfil;
import pt.ul.fc.pagamentos.EscritorContrato;

/** Funções do módulo relatorios. */
public class EscritorHistorico {

    public static void agruparIndice() {
        System.out.println("A agrupar índice");
        cancelarEncomenda();
        GestorPerfil.contarSaldo();
        GestorPerfil.importarMorada();
    }

    public static void cancelarEncomenda() {
        System.out.println("A cancelar encomenda");
        calcularProduto();
        limparEntrega();
    }

    public static void calcularProduto() {
        System.out.println("A calcular produto");
    }

    public static void limparEntrega() {
        System.out.println("A limpar entrega");
        EscritorContrato.reservarContrato();
        EscritorContrato.atualizarPerfil();
    }
}
