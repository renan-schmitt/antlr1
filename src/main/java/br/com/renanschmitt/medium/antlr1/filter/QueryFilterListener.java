package br.com.renanschmitt.medium.antlr1.filter;

import br.com.renanschmitt.medium.antlr1.generated.FilterBaseListener;
import br.com.renanschmitt.medium.antlr1.generated.FilterParser;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class QueryFilterListener extends FilterBaseListener {
  private Integer fieldCounter = 1;
  private Stack<Object> stack;
  private final Stack<FilterResponse> filterResponseStack = new Stack<>();

  public FilterResponse getResult() {
    return filterResponseStack.pop();
  }

  @Override
  public void enterField(FilterParser.FieldContext ctx) {
    stack.push(ctx.getText());
  }

  @Override
  public void enterValue(FilterParser.ValueContext ctx) {
    stack.push(
        ctx.STRING() != null
            ? ctx.STRING().getText().substring(1, ctx.STRING().getText().length() - 1)
            : ctx.getText());
  }

  @Override
  public void enterOperator(FilterParser.OperatorContext ctx) {
    switch (ctx.getText()) {
      case "eq" -> stack.push("=");
      case "lt" -> stack.push("<");
      case "gt" -> stack.push(">");
      case "le" -> stack.push("<=");
      case "ge" -> stack.push(">=");
      case "ne" -> stack.push("<>");
      default -> throw new IllegalArgumentException("Unexpected value: " + ctx.getText());
    }
  }

  @Override
  public void enterExpression(FilterParser.ExpressionContext ctx) {
    stack = new Stack<>();
  }

  @Override
  public void exitExpression(FilterParser.ExpressionContext ctx) {
    if (ctx.AND() != null || ctx.OR() != null) {
      var right = filterResponseStack.pop();
      var left = filterResponseStack.pop();

      Map<Integer, Object> mergedMap = new HashMap<>(left.parameters());
      mergedMap.putAll(right.parameters());

      filterResponseStack.push(
          new FilterResponse(
              left.where() + (ctx.AND() != null ? " and " : " or ") + right.where(), mergedMap));
    } else {
      var value = (String) stack.pop();
      var operator = (String) stack.pop();
      var field = (String) stack.pop();

      String where = String.format("%s %s %s", field, operator, "?" + fieldCounter);
      Map<Integer, Object> parameters = Map.of(fieldCounter, value);

      filterResponseStack.push(new FilterResponse(where, parameters));

      fieldCounter++;
    }
  }
}
