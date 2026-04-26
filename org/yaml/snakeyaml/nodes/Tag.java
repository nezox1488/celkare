package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/Tag.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Tag {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PREFIX = "tag:yaml.org,2002:";
    public static final org.yaml.snakeyaml.nodes.Tag YAML;
    public static final org.yaml.snakeyaml.nodes.Tag MERGE;
    public static final org.yaml.snakeyaml.nodes.Tag SET;
    public static final org.yaml.snakeyaml.nodes.Tag PAIRS;
    public static final org.yaml.snakeyaml.nodes.Tag OMAP;
    public static final org.yaml.snakeyaml.nodes.Tag BINARY;
    public static final org.yaml.snakeyaml.nodes.Tag INT;
    public static final org.yaml.snakeyaml.nodes.Tag FLOAT;
    public static final org.yaml.snakeyaml.nodes.Tag TIMESTAMP;
    public static final org.yaml.snakeyaml.nodes.Tag BOOL;
    public static final org.yaml.snakeyaml.nodes.Tag NULL;
    public static final org.yaml.snakeyaml.nodes.Tag STR;
    public static final org.yaml.snakeyaml.nodes.Tag SEQ;
    public static final org.yaml.snakeyaml.nodes.Tag MAP;
    public static final org.yaml.snakeyaml.nodes.Tag COMMENT;
    protected static final java.util.Map COMPATIBILITY_MAP;
    private final java.lang.String value;
    private boolean secondary;

    // ========== МЕТОДЫ ==========

    public Tag(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Tag must be provided.", "Tag must not be empty.", "Tag must not contain leading o..." и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.IllegalArgumentException.<init>, java.lang.String.trim
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.secondary, org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tag(java.lang.Class arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Class for tag must be provided...", "tag:yaml.org,2002:"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.secondary, org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tag(java.net.URI arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "URI for tag must be provided."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.net.URI.toASCIIString
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.secondary, org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSecondary() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.secondary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean startsWith(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getClassName() {
        // Байткод инструкций: 26
        // Строковые константы: "tag:yaml.org,2002:", "Invalid tag: ", "tag:yaml.org,2002:"
        // Вызовы методов: java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.nodes.Tag.getValue, java.lang.String.equals
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isCompatible(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.get, java.util.Set.contains
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.COMPATIBILITY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matches(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "tag:yaml.org,2002:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName, java.lang.StringBuilder.toString, java.lang.String.equals
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
