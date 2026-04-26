package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/TaggedIOException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TaggedIOException extends org.apache.commons.io.IOExceptionWithCause {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6994123481142850163;
    private final java.io.Serializable tag;

    // ========== МЕТОДЫ ==========

    public static boolean isTaggedWith(java.lang.Throwable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: org.apache.commons.io.TaggedIOException.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void throwCauseIfTaggedWith(java.lang.Throwable arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.TaggedIOException.isTaggedWith, org.apache.commons.io.TaggedIOException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TaggedIOException(java.io.IOException arg0, java.io.Serializable arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.IOException.getMessage, org.apache.commons.io.IOExceptionWithCause.<init>
        // Доступ к полям: org.apache.commons.io.TaggedIOException.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Serializable getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.TaggedIOException.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.IOException getCause() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.IOExceptionWithCause.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getCause() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.TaggedIOException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
