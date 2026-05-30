import errores.ManejadorErrores;
import gen.IndustrialDSLLexer;
import gen.IndustrialDSLParser;
import generador.GeneradorJSON;
import semantico.AnalizadorSemantico;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * Punto de entrada del compilador. Orquesta las cuatro fases:
 *   1. Analisis lexico
 *   2. Analisis sintactico
 *   3. Analisis semantico
 *   4. Generacion de salida (JSON)
 *
 * Uso:  java Principal <ruta-archivo.ind>
 */
public class Principal {

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Uso: java Principal <archivo.ind>");
            return;
        }
        String ruta = args[0];

        ManejadorErrores erroresLex = new ManejadorErrores("Lexico");
        ManejadorErrores erroresSin = new ManejadorErrores("Sintactico");
        ManejadorErrores erroresSem = new ManejadorErrores("Semantico");

        // Fase 1: lexico
        IndustrialDSLLexer lexer = new IndustrialDSLLexer(CharStreams.fromFileName(ruta));
        lexer.removeErrorListeners();
        lexer.addErrorListener(erroresLex);

        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // Fase 2: sintactico
        IndustrialDSLParser parser = new IndustrialDSLParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(erroresSin);

        ParseTree arbol = parser.programa();

        if (erroresLex.hayErrores() || erroresSin.hayErrores()) {
            System.out.println("Compilacion abortada: errores en analisis lexico/sintactico");
            erroresLex.imprimir();
            erroresSin.imprimir();
            return;
        }

        // Fase 3: semantico
        AnalizadorSemantico semantico = new AnalizadorSemantico(erroresSem);
        semantico.visit(arbol);

        if (erroresSem.hayErrores()) {
            System.out.println("Compilacion abortada: errores semanticos");
            erroresSem.imprimir();
            return;
        }

        // Fase 4: generacion de codigo
        System.out.println("Compilacion exitosa. Salida JSON:\n");
        System.out.println(new GeneradorJSON().generar(arbol));
    }
}