// Generated from C:/Users/diego/IdeaProjects/compilador-ind/src/IndustrialDSL.g4 by ANTLR 4.13.2
package gen;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link IndustrialDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface IndustrialDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(IndustrialDSLParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#instruccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruccion(IndustrialDSLParser.InstruccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#instMaquina}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstMaquina(IndustrialDSLParser.InstMaquinaContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#instProceso}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstProceso(IndustrialDSLParser.InstProcesoContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#instSensor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstSensor(IndustrialDSLParser.InstSensorContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#instCondicion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstCondicion(IndustrialDSLParser.InstCondicionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#accion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccion(IndustrialDSLParser.AccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link IndustrialDSLParser#operador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperador(IndustrialDSLParser.OperadorContext ctx);
}