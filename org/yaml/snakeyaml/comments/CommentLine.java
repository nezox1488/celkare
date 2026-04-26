package org.yaml.snakeyaml.comments;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/comments/CommentLine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CommentLine {

    // ========== ПОЛЯ ==========
    private org.yaml.snakeyaml.error.Mark startMark;
    private org.yaml.snakeyaml.error.Mark endMark;
    private java.lang.String value;
    private org.yaml.snakeyaml.comments.CommentType commentType;

    // ========== МЕТОДЫ ==========

    public CommentLine(org.yaml.snakeyaml.events.CommentEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.events.CommentEvent.getStartMark, org.yaml.snakeyaml.events.CommentEvent.getEndMark, org.yaml.snakeyaml.events.CommentEvent.getValue, org.yaml.snakeyaml.events.CommentEvent.getCommentType, org.yaml.snakeyaml.comments.CommentLine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CommentLine(org.yaml.snakeyaml.error.Mark arg0, org.yaml.snakeyaml.error.Mark arg1, java.lang.String arg2, org.yaml.snakeyaml.comments.CommentType arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentLine.startMark, org.yaml.snakeyaml.comments.CommentLine.endMark, org.yaml.snakeyaml.comments.CommentLine.value, org.yaml.snakeyaml.comments.CommentLine.commentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.error.Mark getEndMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentLine.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.error.Mark getStartMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentLine.startMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.comments.CommentType getCommentType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentLine.commentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentLine.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "<", " (type=", ", value=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, org.yaml.snakeyaml.comments.CommentLine.getCommentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
