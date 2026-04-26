package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/Event.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Event {

    // ========== ПОЛЯ ==========
    private final org.yaml.snakeyaml.error.Mark startMark;
    private final org.yaml.snakeyaml.error.Mark endMark;

    // ========== МЕТОДЫ ==========

    public Event(org.yaml.snakeyaml.error.Mark arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.Event.startMark, org.yaml.snakeyaml.events.Event.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "<", "(", ")>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, org.yaml.snakeyaml.events.Event.getArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.error.Mark getStartMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.Event.startMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.error.Mark getEndMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.Event.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getArguments() {
        // Байткод инструкций: 2
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean method1(org.yaml.snakeyaml.events.Event$ID arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.events.Event.getEventId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract org.yaml.snakeyaml.events.Event$ID getEventId();

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.events.Event.toString, java.lang.Object.toString, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.events.Event.toString, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
