grammar AeroScript;

@header {
package no.uio.aeroscript.antlr;
}

// Whitespace and comments added
WS           : [ \t\r\n\u000C]+ -> channel(HIDDEN);
COMMENT      : '/*' .*? '*/' -> channel(HIDDEN) ;
LINE_COMMENT : '//' ~[\r\n]* -> channel(HIDDEN) ;

LCURL   : '{';
RCURL   : '}';
LSQUARE : '[';
RSQUARE : ']';
LPAREN  : '(';
RPAREN  : ')';

NEG     : '--';
SEMI    : ';';
COMMA   : ',';
GREATER : '>';
PLUS    : '+';
MINUS   : '-';
TIMES   : '*';

// Added
ARROW   : '->';
ON      : 'on';
OBSTACLE: 'obstacle';
LOW_BATTERY: 'low battery';
MESSAGE: 'message';
FOR    : 'for';
S       : 's';
ATSPEED   : 'at speed';
RETURN  : 'return to base';
MOVE    : 'move';
TURN    : 'turn';
TO      : 'to';
BY      : 'by';
ASCEND: 'ascend by';
DESEND: 'descend by';
GROUND : 'descend to ground';
RIGHT: 'right';
LEFT: 'left';

// Define all the elements of the language for the various keywords that you need
RANDOM  : 'random';
POINT   : 'point';

// Keywords
ID: [a-zA-Z_]+; // Allow underscore in ID
NUMBER: '-'?[0-9]+('.'[0-9]+)?;

// Entry point
program : execution+ EOF ; // eventuelt execution (execution)* 
execution : startArrow=ARROW? startid= ID LCURL (statement)* RCURL (endArrow= ARROW endid= ID)?; 

// Statements
statement   : action | reaction | execution ; 

reaction : ON event ARROW ID;
event : OBSTACLE | LOW_BATTERY | MESSAGE LSQUARE ID RSQUARE;
action : (acDock | acMove | acTurn | acAscend | acDescend) 
         (FOR expression S | ATSPEED expression)?;


acDock : RETURN;
acMove : MOVE (TO | BY) expression ;
acTurn : TURN (RIGHT | LEFT)? BY expression;
acAscend : ASCEND expression;
acDescend : DESEND expression | GROUND;

expression : expression (PLUS | MINUS | TIMES) expression |
             NEG expression |
             RANDOM range? |
             POINT point |
             NUMBER |
             LPAREN expression RPAREN;

point : LPAREN expression COMMA expression RPAREN;
range : LSQUARE expression COMMA expression RSQUARE;
