package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/TaggedInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TaggedInputStream extends org.apache.commons.io.input.ProxyInputStream {

    // ========== ПОЛЯ ==========
    private final java.io.Serializable tag;

    // ========== МЕТОДЫ ==========

    public TaggedInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>, java.util.UUID.randomUUID
        // Доступ к полям: org.apache.commons.io.input.TaggedInputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCauseOf(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.TaggedIOException.isTaggedWith
        // Доступ к полям: org.apache.commons.io.input.TaggedInputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void throwIfCauseOf(java.lang.Throwable arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.TaggedIOException.throwCauseIfTaggedWith
        // Доступ к полям: org.apache.commons.io.input.TaggedInputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleIOException(java.io.IOException arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.TaggedIOException.<init>
        // Доступ к полям: org.apache.commons.io.input.TaggedInputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
