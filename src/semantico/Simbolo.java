package semantico;

/**
 * Representa una entrada de la tabla de simbolos: maquinas, sensores y procesos
 * declarados en el programa fuente.
 */
public class Simbolo {

    public enum Tipo { MAQUINA, SENSOR, PROCESO }

    private final String nombre;
    private final Tipo tipo;
    private final int linea;
    private Integer valor; // unicamente para sensores

    public Simbolo(String nombre, Tipo tipo, int linea) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.linea = linea;
    }

    public String getNombre()   { return nombre; }
    public Tipo   getTipo()     { return tipo; }
    public int    getLinea()    { return linea; }
    public Integer getValor()   { return valor; }
    public void   setValor(Integer valor) { this.valor = valor; }

    @Override
    public String toString() {
        return tipo + " " + nombre + (valor != null ? " = " + valor : "");
    }
}