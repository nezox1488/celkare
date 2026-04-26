package org.yaml.snakeyaml.comments;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/comments/CommentEventsCollector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CommentEventsCollector {

    // ========== ПОЛЯ ==========
    private java.util.List commentLineList;
    private java.util.Queue eventSource;
    private org.yaml.snakeyaml.comments.CommentType[] expectedCommentTypes;

    // ========== МЕТОДЫ ==========

    public CommentEventsCollector(org.yaml.snakeyaml.parser.Parser arg0, org.yaml.snakeyaml.comments.CommentType[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.comments.CommentEventsCollector$1.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.eventSource, org.yaml.snakeyaml.comments.CommentEventsCollector.expectedCommentTypes, org.yaml.snakeyaml.comments.CommentEventsCollector.commentLineList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CommentEventsCollector(java.util.Queue arg0, org.yaml.snakeyaml.comments.CommentType[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.eventSource, org.yaml.snakeyaml.comments.CommentEventsCollector.expectedCommentTypes, org.yaml.snakeyaml.comments.CommentEventsCollector.commentLineList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isEventExpected(org.yaml.snakeyaml.events.Event arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.yaml.snakeyaml.events.Event.is, org.yaml.snakeyaml.events.CommentEvent.getCommentType
        // Доступ к полям: org.yaml.snakeyaml.events.Event$ID.Comment, org.yaml.snakeyaml.comments.CommentEventsCollector.expectedCommentTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.comments.CommentEventsCollector collectEvents() {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.collectEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event collectEvents(org.yaml.snakeyaml.events.Event arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.isEventExpected, org.yaml.snakeyaml.comments.CommentLine.<init>, java.util.List.add, java.util.Queue.peek, java.util.Queue.poll
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.commentLineList, org.yaml.snakeyaml.comments.CommentEventsCollector.eventSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event collectEventsAndPoll(org.yaml.snakeyaml.events.Event arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.collectEvents, java.util.Queue.poll
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.eventSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List consume() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.commentLineList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: org.yaml.snakeyaml.comments.CommentEventsCollector.commentLineList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
