package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/MappingNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MappingNode extends org.yaml.snakeyaml.nodes.CollectionNode {

    // ========== ПОЛЯ ==========
    private java.util.List value;
    private boolean merged;

    // ========== МЕТОДЫ ==========

    public MappingNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.util.List arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.DumperOptions$FlowStyle arg5) {
        // Байткод инструкций: 24
        // Строковые константы: "value in a Node is required."
        // Вызовы методов: org.yaml.snakeyaml.nodes.CollectionNode.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.merged, org.yaml.snakeyaml.nodes.MappingNode.value, org.yaml.snakeyaml.nodes.MappingNode.resolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MappingNode(org.yaml.snakeyaml.nodes.Tag arg0, java.util.List arg1, org.yaml.snakeyaml.DumperOptions$FlowStyle arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MappingNode(org.yaml.snakeyaml.nodes.Tag arg0, boolean arg1, java.util.List arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, java.lang.Boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.MappingNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MappingNode(org.yaml.snakeyaml.nodes.Tag arg0, java.util.List arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.MappingNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.NodeId getNodeId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.mapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOnlyKeyType(java.lang.Class arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.NodeTuple.getKeyNode, org.yaml.snakeyaml.nodes.Node.setType
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTypes(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.NodeTuple.getValueNode, org.yaml.snakeyaml.nodes.Node.setType
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 78
        // Строковые константы: "{ key=", "; value=", " }" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMerged(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.merged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMerged() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.MappingNode.merged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
