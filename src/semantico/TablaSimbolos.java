package semantico;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tabla de simbolos del compilador. Se usa LinkedHashMap para conservar el
 * orden de declaracion y poder imprimir un reporte legible al final.
 */
public class TablaSimbolos {

    private final Map<String, Simbolo> entradas = new LinkedHashMap<>();

    /** Inserta el simbolo. Devuelve false si ya existia (declaracion duplicada). */
    public boolean declarar(Simbolo s) {
        if (entradas.containsKey(s.getNombre())) return false;
        entradas.put(s.getNombre(), s);
        return true;
    }

    public Simbolo buscar(String nombre) {
        return entradas.get(nombre);
    }

    public boolean existe(String nombre) {
        return entradas.containsKey(nombre);
    }

    public Map<String, Simbolo> obtenerTodos() {
        return entradas;
    }
}