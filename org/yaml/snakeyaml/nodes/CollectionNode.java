package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/CollectionNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CollectionNode extends org.yaml.snakeyaml.nodes.Node {

    // ========== ПОЛЯ ==========
    private org.yaml.snakeyaml.DumperOptions$FlowStyle flowStyle;

    // ========== МЕТОДЫ ==========

    public CollectionNode(org.yaml.snakeyaml.nodes.Tag arg0, org.yaml.snakeyaml.error.Mark arg1, org.yaml.snakeyaml.error.Mark arg2, org.yaml.snakeyaml.DumperOptions$FlowStyle arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.<init>, org.yaml.snakeyaml.nodes.CollectionNode.setFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CollectionNode(org.yaml.snakeyaml.nodes.Tag arg0, org.yaml.snakeyaml.error.Mark arg1, org.yaml.snakeyaml.error.Mark arg2, java.lang.Boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.CollectionNode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.List getValue();

    public org.yaml.snakeyaml.DumperOptions$FlowStyle getFlowStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.CollectionNode.flowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFlowStyle(org.yaml.snakeyaml.DumperOptions$FlowStyle arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Flow style must be provided."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.CollectionNode.flowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFlowStyle(java.lang.Boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.nodes.CollectionNode.setFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEndMark(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.CollectionNode.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
