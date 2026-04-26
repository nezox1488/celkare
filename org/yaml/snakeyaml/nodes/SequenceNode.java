package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/SequenceNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SequenceNode extends org.yaml.snakeyaml.nodes.CollectionNode {

    // ========== ПОЛЯ ==========
    private final java.util.List value;

    // ========== МЕТОДЫ ==========

    public SequenceNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.util.List arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.DumperOptions$FlowStyle arg5) {
        // Байткод инструкций: 21
        // Строковые константы: "value in a Node is required."
        // Вызовы методов: org.yaml.snakeyaml.nodes.CollectionNode.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.SequenceNode.value, org.yaml.snakeyaml.nodes.SequenceNode.resolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequenceNode(org.yaml.snakeyaml.nodes.Tag arg0, java.util.List arg1, org.yaml.snakeyaml.DumperOptions$FlowStyle arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.nodes.SequenceNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequenceNode(org.yaml.snakeyaml.nodes.Tag arg0, java.util.List arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.SequenceNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SequenceNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.util.List arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, java.lang.Boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.SequenceNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.NodeId getNodeId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.sequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.SequenceNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setListType(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.Node.setType
        // Доступ к полям: org.yaml.snakeyaml.nodes.SequenceNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "<", " (tag=", ", value=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, org.yaml.snakeyaml.nodes.SequenceNode.getTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
