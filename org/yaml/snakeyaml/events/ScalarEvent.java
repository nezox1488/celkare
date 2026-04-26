package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/ScalarEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ScalarEvent extends org.yaml.snakeyaml.events.NodeEvent {

    // ========== ПОЛЯ ==========
    private final java.lang.String tag;
    private final org.yaml.snakeyaml.DumperOptions$ScalarStyle style;
    private final java.lang.String value;
    private final org.yaml.snakeyaml.events.ImplicitTuple implicit;

    // ========== МЕТОДЫ ==========

    public ScalarEvent(java.lang.String arg0, java.lang.String arg1, org.yaml.snakeyaml.events.ImplicitTuple arg2, java.lang.String arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.error.Mark arg5, org.yaml.snakeyaml.DumperOptions$ScalarStyle arg6) {
        // Байткод инструкций: 34
        // Строковые константы: "Value must be provided.", "Style must be provided."
        // Вызовы методов: org.yaml.snakeyaml.events.NodeEvent.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.tag, org.yaml.snakeyaml.events.ScalarEvent.implicit, org.yaml.snakeyaml.events.ScalarEvent.value, org.yaml.snakeyaml.events.ScalarEvent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ScalarEvent(java.lang.String arg0, java.lang.String arg1, org.yaml.snakeyaml.events.ImplicitTuple arg2, java.lang.String arg3, org.yaml.snakeyaml.error.Mark arg4, org.yaml.snakeyaml.error.Mark arg5, java.lang.Character arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$ScalarStyle.createStyle, org.yaml.snakeyaml.events.ScalarEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.DumperOptions$ScalarStyle getScalarStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Character getStyle() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$ScalarStyle.getChar
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.ImplicitTuple getImplicit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.implicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getArguments() {
        // Байткод инструкций: 23
        // Строковые константы: ", tag=", ", ", ", value="
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.events.NodeEvent.getArguments, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.tag, org.yaml.snakeyaml.events.ScalarEvent.implicit, org.yaml.snakeyaml.events.ScalarEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event$ID getEventId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.events.Event$ID.Scalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPlain() {
        // Байткод инструкций: 10
        // Доступ к полям: org.yaml.snakeyaml.events.ScalarEvent.style, org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
