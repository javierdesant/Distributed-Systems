package com.javierdesant.sheet4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

public record Method(String name, Collection<String> arguments) {

    public static Method[] parse(String s) {
        return Method.parse(s.trim()
                .split(" "));
    }

    // Array of "method(param1,param2)"
    public static Method[] parse(String[] s) {
        return Arrays.stream(s)
                .map(Method::parseMethod)
                .filter(Objects::nonNull)
                .toArray(Method[]::new);
    }

    private static Method parseMethod(String method) {
        Method res = null;

        if (method.contains("(") && method.contains(")")) {
            method = method.trim();
            String name = method.substring(0, method.indexOf("("));
            String sargs = method.substring(method.indexOf("(") + 1, method.lastIndexOf(")"));
            Collection<String> args = Arrays.asList(sargs.split(","));

            res = new Method(name, args);
        } else if (method.contains("(") || method.contains(")")) {
            System.err.println(" Method was read as " + method + ", please use the correct format");
            System.err.println(" Expected format: method(param1,param2)");
        } else {
            System.err.println(" Invalid method: " + method);
        }

        return res;
    }

    @Override
    public String toString() {
        return name + "(" + String.join(",", arguments) + ")";
    }
}
