package br.com.renanschmitt.medium.antlr1.filter;

import java.util.Map;

public record FilterResponse(String where, Map<Integer, Object> parameters) {}
