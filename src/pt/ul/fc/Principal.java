package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.m125azul.parte1.FoiSemMaisNemMenos;
import pt.ul.fc.m125azul.parte1.NemMurosParaDerrubar;
import pt.ul.fc.m125azul.parte2.TalvezUmDiaMeEncontre;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        FoiSemMaisNemMenos.foiSemMaisNemMenos();
        FoiSemMaisNemMenos.queUmDiaSeleiA125Azul();
        NemMurosParaDerrubar.deUmaFormaOuOutraHaDeHaverUmaHoraParaAVontadeDe();
        NemMurosParaDerrubar.soQueAFrenteOBailadoDoCalorVaiMeArrastandoParaO();
        NemMurosParaDerrubar.eComOArNaCaraVouSentindoDesafiosQueNuncaNinguem();
        TalvezUmDiaMeEncontre.talvezUmDiaMeEncontre();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
