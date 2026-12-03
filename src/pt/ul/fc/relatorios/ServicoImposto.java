package pt.ul.fc.relatorios;

import pt.ul.fc.clientes.LeitorCliente;
import pt.ul.fc.faturacao.EscritorResumo;
import pt.ul.fc.faturacao.GestorStock;

/** Funções do módulo relatorios. */
public class ServicoImposto {

    public static void prepararMensagem() {
        System.out.println("A preparar mensagem");
    }

    public static void enviarSessao() {
        System.out.println("A enviar sessão");
        comporLote();
        comporRegisto();
    }

    public static void comporLote() {
        System.out.println("A compor lote");
    }

    public static void comporRegisto() {
        System.out.println("A compor registo");
    }

    public static void guardarMensagem() {
        System.out.println("A guardar mensagem");
        indexarContrato();
        EscritorHistorico.agruparIndice();
        LeitorCliente.cancelarImposto();
        EscritorResumo.limparEncomenda();
        EscritorResumo.atualizarArmazem();
        EscritorResumo.contarPerfil();
        EscritorResumo.calcularEtiqueta();
        EscritorResumo.prepararTabela();
        GestorStock.reservarTransportadora();
        // Atraso de teste já retirado (0).
        GestorStock.escreverInventario(0);
        // Já foi posto a 0, ok!
        GestorStock.prepararUtilizador(0);
        GestorStock.normalizarFornecedor();
    }

    public static void indexarContrato() {
        System.out.println("A indexar contrato");
    }
}
