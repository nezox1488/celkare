package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/ScalarNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScalarNode extends org.yaml.snakeyaml.nodes.Node {

    // ========== ПОЛЯ ==========
    private org.yaml.snakeyaml.DumperOptions$ScalarStyle style;
    private java.lang.String value;

    // ========== МЕТОДЫ ==========

    public ScalarNode(org.yaml.snakeyaml.nodes.Tag arg0, java.lang.String arg1, org.yaml.snakeyaml.error.Mark arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.DumperOptions$ScalarStyle arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.nodes.ScalarNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScalarNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.lang.String arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.DumperOptions$ScalarStyle arg5) {
        // Байткод инструкций: 31
        // Строковые константы: "value in a Node is required.", "Scalar style must be provided."
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.ScalarNode.value, org.yaml.snakeyaml.nodes.ScalarNode.style, org.yaml.snakeyaml.nodes.ScalarNode.resolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScalarNode(org.yaml.snakeyaml.nodes.Tag arg0, java.lang.String arg1, org.yaml.snakeyaml.error.Mark arg2, org.yaml.snakeyaml.error.Mark arg3, java.lang.Character arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$ScalarStyle.createStyle, org.yaml.snakeyaml.nodes.ScalarNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScalarNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.lang.String arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, java.lang.Character arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$ScalarStyle.createStyle, org.yaml.snakeyaml.nodes.ScalarNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Character getStyle() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$ScalarStyle.getChar
        // Доступ к полям: org.yaml.snakeyaml.nodes.ScalarNode.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.DumperOptions$ScalarStyle getScalarStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.ScalarNode.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.NodeId getNodeId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.scalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.ScalarNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "<", " (tag=", ", value=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, org.yaml.snakeyaml.nodes.ScalarNode.getTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPlain() {
        // Байткод инструкций: 10
        // Доступ к полям: org.yaml.snakeyaml.nodes.ScalarNode.style, org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
