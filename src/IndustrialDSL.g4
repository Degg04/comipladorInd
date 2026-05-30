grammar IndustrialDSL;

// Regla inicial: un programa es una o mas instrucciones
programa
    : instruccion+ EOF
    ;

instruccion
    : instMaquina
    | instProceso
    | instSensor
    | instCondicion
    ;

// maquina ID accion;     ej: maquina Motor iniciar;
instMaquina
    : 'maquina' ID accion ';'
    ;

// proceso ID accion;     ej: proceso Empaque iniciar;
instProceso
    : 'proceso' ID accion ';'
    ;

// sensor ID = NUMERO;    ej: sensor temperatura = 85;
instSensor
    : 'sensor' ID '=' NUMERO ';'
    ;

// si ID operador NUMERO entonces accion ID;
instCondicion
    : 'si' ID operador NUMERO 'entonces' accion ID ';'
    ;

accion
    : 'iniciar'
    | 'detener'
    ;

operador
    : '>' | '<' | '>=' | '<=' | '=='
    ;

// Identificadores y numeros
ID      : [a-zA-Z][a-zA-Z0-9_]* ;
NUMERO  : [0-9]+ ;

// Ignorados
WS          : [ \t\r\n]+ -> skip ;
COMENTARIO  : '//' ~[\r\n]* -> skip ;