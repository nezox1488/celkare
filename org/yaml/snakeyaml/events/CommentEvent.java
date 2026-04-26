package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/CommentEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CommentEvent extends org.yaml.snakeyaml.events.Event {

    // ========== ПОЛЯ ==========
    private final org.yaml.snakeyaml.comments.CommentType type;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    public CommentEvent(org.yaml.snakeyaml.comments.CommentType arg0, java.lang.String arg1, org.yaml.snakeyaml.error.Mark arg2, org.yaml.snakeyaml.error.Mark arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "Event Type must be provided.", "Value must be provided."
        // Вызовы методов: org.yaml.snakeyaml.events.Event.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.CommentEvent.type, org.yaml.snakeyaml.events.CommentEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.CommentEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.comments.CommentType getCommentType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.CommentEvent.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getArguments() {
        // Байткод инструкций: 18
        // Строковые константы: "type=", ", value="
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.events.Event.getArguments, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.events.CommentEvent.type, org.yaml.snakeyaml.events.CommentEvent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event$ID getEventId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.events.Event$ID.Comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
