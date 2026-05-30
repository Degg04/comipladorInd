package errores;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

import java.util.ArrayList;
import java.util.List;

/**
 * Centraliza la recoleccion de errores de las distintas fases del compilador.
 * Se conecta a ANTLR mediante BaseErrorListener para capturar errores lexicos
 * y sintacticos, y expone agregar() para que el analizador semantico anote
 * sus propios errores.
 */
public class ManejadorErrores extends BaseErrorListener {

    private final String fase;
    private final List<String> errores = new ArrayList<>();

    public ManejadorErrores(String fase) {
        this.fase = fase;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer,
                            Object offendingSymbol,
                            int linea,
                            int columna,
                            String msg,
                            RecognitionException e) {
        errores.add("[" + fase + "] Linea " + linea + ":" + columna + "  " + msg);
    }

    public void agregar(String mensaje) {
        errores.add(mensaje);
    }

    public boolean hayErrores()       { return !errores.isEmpty(); }
    public List<String> obtenerErrores() { return errores; }

    public void imprimir() {
        for (String e : errores) System.err.println(e);
    }
}