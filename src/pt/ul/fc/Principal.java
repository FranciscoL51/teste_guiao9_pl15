package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.movimentoperpetuoassociativo.parte1.AgoraSimDamosAVoltaAIsto;
import pt.ul.fc.movimentoperpetuoassociativo.parte2.AgoraSimCantamosComVontade;
import pt.ul.fc.movimentoperpetuoassociativo.parte2.VaoSemMimQueEuVouLaTer;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        AgoraSimDamosAVoltaAIsto.agoraSimDamosAVoltaAIsto();
        AgoraSimCantamosComVontade.agoraNaoQueHaEngarrafamentos();
        AgoraSimCantamosComVontade.vaoSemMimQueEuVouLaTer();
        VaoSemMimQueEuVouLaTer.vaoSemMimQueEuVouLaTer();
        VaoSemMimQueEuVouLaTer.vaoSemMimQueEuVouLaTer2();
        VaoSemMimQueEuVouLaTer.vaoSemMimQueEuVouLaTer3();
        VaoSemMimQueEuVouLaTer.vaoSemMimQueEuVouLaTer4();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
