package org.yaml.snakeyaml.resolver;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/resolver/Resolver.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Resolver {

    // ========== ПОЛЯ ==========
    public static final java.util.regex.Pattern BOOL;
    public static final java.util.regex.Pattern FLOAT;
    public static final java.util.regex.Pattern INT;
    public static final java.util.regex.Pattern MERGE;
    public static final java.util.regex.Pattern NULL;
    public static final java.util.regex.Pattern EMPTY;
    public static final java.util.regex.Pattern TIMESTAMP;
    public static final java.util.regex.Pattern VALUE;
    public static final java.util.regex.Pattern YAML;
    protected java.util.Map yamlImplicitResolvers;

    // ========== МЕТОДЫ ==========

    protected void addImplicitResolvers() {
        // Байткод инструкций: 41
        // Строковые константы: "yYnNtTfFoO", "-+0123456789", "-+0123456789." и еще 4
        // Вызовы методов: org.yaml.snakeyaml.resolver.Resolver.addImplicitResolver
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.BOOL, org.yaml.snakeyaml.resolver.Resolver.BOOL, org.yaml.snakeyaml.nodes.Tag.INT, org.yaml.snakeyaml.resolver.Resolver.INT, org.yaml.snakeyaml.nodes.Tag.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Resolver() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, org.yaml.snakeyaml.resolver.Resolver.addImplicitResolvers
        // Доступ к полям: org.yaml.snakeyaml.resolver.Resolver.yamlImplicitResolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addImplicitResolver(org.yaml.snakeyaml.nodes.Tag arg0, java.util.regex.Pattern arg1, java.lang.String arg2) {
        // Байткод инструкций: 85
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>, java.util.Map.put, org.yaml.snakeyaml.resolver.ResolverTuple.<init>, java.util.List.add и другие...
        // Доступ к полям: org.yaml.snakeyaml.resolver.Resolver.yamlImplicitResolvers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.Tag resolve(org.yaml.snakeyaml.nodes.NodeId arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 106
        // Вызовы методов: java.lang.String.length, java.lang.Character.valueOf, java.util.Map.get, java.lang.String.charAt, java.util.List.iterator и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.scalar, org.yaml.snakeyaml.resolver.Resolver.yamlImplicitResolvers, org.yaml.snakeyaml.resolver.Resolver$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId, org.yaml.snakeyaml.nodes.Tag.STR, org.yaml.snakeyaml.nodes.Tag.SEQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
