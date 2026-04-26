package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/CollectionStartEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CollectionStartEvent extends org.yaml.snakeyaml.events.NodeEvent {

    // ========== ПОЛЯ ==========
    private final java.lang.String tag;
    private final boolean implicit;
    private final org.yaml.snakeyaml.DumperOptions$FlowStyle flowStyle;

    // ========== МЕТОДЫ ==========

    public CollectionStartEvent(java.lang.String arg0, java.lang.String arg1, boolean arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.DumperOptions$FlowStyle arg5) {
        // Байткод инструкций: 23
        // Строковые константы: "Flow style must be provided."
        // Вызовы методов: org.yaml.snakeyaml.events.NodeEvent.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.CollectionStartEvent.tag, org.yaml.snakeyaml.events.CollectionStartEvent.implicit, org.yaml.snakeyaml.events.CollectionStartEvent.flowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CollectionStartEvent(java.lang.String arg0, java.lang.String arg1, boolean arg2, org.yaml.snakeyaml.error.Mark arg3, org.yaml.snakeyaml.error.Mark arg4, java.lang.Boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$FlowStyle.fromBoolean, org.yaml.snakeyaml.events.CollectionStartEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.CollectionStartEvent.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getImplicit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.CollectionStartEvent.implicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.DumperOptions$FlowStyle getFlowStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.CollectionStartEvent.flowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getArguments() {
        // Байткод инструкций: 18
        // Строковые константы: ", tag=", ", implicit="
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.events.NodeEvent.getArguments, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.events.CollectionStartEvent.tag, org.yaml.snakeyaml.events.CollectionStartEvent.implicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFlow() {
        // Байткод инструкций: 10
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions$FlowStyle.FLOW, org.yaml.snakeyaml.events.CollectionStartEvent.flowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
