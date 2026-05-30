package semantico;

import errores.ManejadorErrores;
import gen.IndustrialDSLBaseVisitor;
import gen.IndustrialDSLParser;

/**
 * Recorre el arbol sintactico y aplica las reglas semanticas del DSL:
 *   - 'maquina X iniciar' declara X (error si ya existe).
 *   - 'maquina X detener' requiere que X exista como MAQUINA.
 *   - 'proceso X' funciona igual que maquina.
 *   - 'sensor X = N' declara un sensor (error si ya existe).
 *   - 'si X op N entonces accion Y' requiere que X sea SENSOR y Y sea
 *      MAQUINA o PROCESO previamente declarados.
 */
public class AnalizadorSemantico extends IndustrialDSLBaseVisitor<Void> {

    private final TablaSimbolos tabla = new TablaSimbolos();
    private final ManejadorErrores errores;

    public AnalizadorSemantico(ManejadorErrores errores) {
        this.errores = errores;
    }

    public TablaSimbolos getTabla() {
        return tabla;
    }

    @Override
    public Void visitInstMaquina(IndustrialDSLParser.InstMaquinaContext ctx) {
        procesarDispositivo(ctx.ID().getText(),
                ctx.accion().getText(),
                ctx.ID().getSymbol().getLine(),
                Simbolo.Tipo.MAQUINA);
        return null;
    }

    @Override
    public Void visitInstProceso(IndustrialDSLParser.InstProcesoContext ctx) {
        procesarDispositivo(ctx.ID().getText(),
                ctx.accion().getText(),
                ctx.ID().getSymbol().getLine(),
                Simbolo.Tipo.PROCESO);
        return null;
    }

    @Override
    public Void visitInstSensor(IndustrialDSLParser.InstSensorContext ctx) {
        String nombre = ctx.ID().getText();
        int linea = ctx.ID().getSymbol().getLine();
        int valor = Integer.parseInt(ctx.NUMERO().getText());

        if (tabla.existe(nombre)) {
            errores.agregar("[Semantico] Linea " + linea +
                    "  Declaracion duplicada del sensor '" + nombre + "'");
            return null;
        }
        Simbolo s = new Simbolo(nombre, Simbolo.Tipo.SENSOR, linea);
        s.setValor(valor);
        tabla.declarar(s);
        return null;
    }

    @Override
    public Void visitInstCondicion(IndustrialDSLParser.InstCondicionContext ctx) {
        String sensor   = ctx.ID(0).getText();
        String objetivo = ctx.ID(1).getText();
        int linea       = ctx.ID(0).getSymbol().getLine();

        Simbolo sSensor = tabla.buscar(sensor);
        if (sSensor == null) {
            errores.agregar("[Semantico] Linea " + linea +
                    "  El sensor '" + sensor + "' no fue declarado");
        } else if (sSensor.getTipo() != Simbolo.Tipo.SENSOR) {
            errores.agregar("[Semantico] Linea " + linea +
                    "  '" + sensor + "' no es un sensor, no puede usarse en una condicion");
        }

        Simbolo sObjetivo = tabla.buscar(objetivo);
        if (sObjetivo == null) {
            errores.agregar("[Semantico] Linea " + linea +
                    "  El objetivo '" + objetivo + "' no fue declarado");
        } else if (sObjetivo.getTipo() == Simbolo.Tipo.SENSOR) {
            errores.agregar("[Semantico] Linea " + linea +
                    "  No se puede aplicar una accion sobre el sensor '" + objetivo + "'");
        }
        return null;
    }

    /**
     * Logica comun para maquinas y procesos: 'iniciar' declara, 'detener' requiere
     * declaracion previa.
     */
    private void procesarDispositivo(String nombre, String accion, int linea, Simbolo.Tipo tipo) {
        Simbolo existente = tabla.buscar(nombre);

        if (accion.equals("iniciar")) {
            if (existente != null) {
                errores.agregar("[Semantico] Linea " + linea +
                        "  Declaracion duplicada de '" + nombre + "'");
            } else {
                tabla.declarar(new Simbolo(nombre, tipo, linea));
            }
        } else { // detener
            if (existente == null) {
                errores.agregar("[Semantico] Linea " + linea +
                        "  No se puede detener '" + nombre + "': no fue declarado");
            } else if (existente.getTipo() != tipo) {
                errores.agregar("[Semantico] Linea " + linea +
                        "  '" + nombre + "' fue declarado como " + existente.getTipo() +
                        ", no como " + tipo);
            }
        }
    }
}