grammar Filter;

expression: expression AND expression
          | expression OR expression
          | field operator value;

operator: 'eq' | 'ne' | 'gt' | 'ge' | 'lt' | 'le';

value: STRING | number | BOOLEAN | NULL;

number: INTEGER | INTEGER '.' INTEGER;

field: FIELD_NAME;

AND: 'and';
OR: 'or';
NULL: 'null';
BOOLEAN: 'true' | 'false';
STRING: '\'' (~['\\] | '\\' .)* '\'';

INTEGER: [0-9]+;
FIELD_NAME: [a-z] [a-z0-9_-]*;

WS: [ \t\r\n]+ -> skip;