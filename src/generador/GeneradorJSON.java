package generador;

import gen.IndustrialDSLBaseVisitor;
import gen.IndustrialDSLParser;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * Traduccion dirigida por la sintaxis: recorre el arbol y produce un
 * documento JSON con la lista de acciones del programa.
 */
public class GeneradorJSON extends IndustrialDSLBaseVisitor<Void> {

    private final StringBuilder sb = new StringBuilder();
    private boolean primero = true;

    public String generar(ParseTree arbol) {
        sb.setLength(0);
        primero = true;
        sb.append("{\n  \"acciones\": [\n");
        visit(arbol);
        sb.append("\n  ]\n}");
        return sb.toString();
    }

    @Override
    public Void visitInstMaquina(IndustrialDSLParser.InstMaquinaContext ctx) {
        coma();
        sb.append("    { \"tipo\": \"MAQUINA\", \"nombre\": \"")
                .append(ctx.ID().getText())
                .append("\", \"accion\": \"")
                .append(ctx.accion().getText().toUpperCase())
                .append("\" }");
        return null;
    }

    @Override
    public Void visitInstProceso(IndustrialDSLParser.InstProcesoContext ctx) {
        coma();
        sb.append("    { \"tipo\": \"PROCESO\", \"nombre\": \"")
                .append(ctx.ID().getText())
                .append("\", \"accion\": \"")
                .append(ctx.accion().getText().toUpperCase())
                .append("\" }");
        return null;
    }

    @Override
    public Void visitInstSensor(IndustrialDSLParser.InstSensorContext ctx) {
        coma();
        sb.append("    { \"tipo\": \"SENSOR\", \"nombre\": \"")
                .append(ctx.ID().getText())
                .append("\", \"valor\": ")
                .append(ctx.NUMERO().getText())
                .append(" }");
        return null;
    }

    @Override
    public Void visitInstCondicion(IndustrialDSLParser.InstCondicionContext ctx) {
        coma();
        sb.append("    { \"tipo\": \"CONDICION\", \"sensor\": \"")
                .append(ctx.ID(0).getText())
                .append("\", \"operador\": \"")
                .append(ctx.operador().getText())
                .append("\", \"valor\": ")
                .append(ctx.NUMERO().getText())
                .append(", \"accion\": \"")
                .append(ctx.accion().getText().toUpperCase())
                .append("\", \"objetivo\": \"")
                .append(ctx.ID(1).getText())
                .append("\" }");
        return null;
    }

    private void coma() {
        if (!primero) sb.append(",\n");
        primero = false;
    }
}