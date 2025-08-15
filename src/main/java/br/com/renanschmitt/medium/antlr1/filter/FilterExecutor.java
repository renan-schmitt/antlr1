package br.com.renanschmitt.medium.antlr1.filter;

import br.com.renanschmitt.medium.antlr1.generated.FilterLexer;
import br.com.renanschmitt.medium.antlr1.generated.FilterParser;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class FilterExecutor {

  public FilterResponse execute(final String mathExpression) {
    final var lexer = new FilterLexer(CharStreams.fromString(mathExpression));
    final var tokens = new CommonTokenStream(lexer);
    final var parser = new FilterParser(tokens);
    parser.addErrorListener();
    final var parseTree = parser.expression();
    final var parseWalker = new ParseTreeWalker();
    final var listener = new QueryFilterListener();
    parseWalker.walk(listener, parseTree);

    return listener.getResult();
  }
}
