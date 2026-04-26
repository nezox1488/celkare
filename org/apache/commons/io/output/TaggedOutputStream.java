package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/TaggedOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TaggedOutputStream extends org.apache.commons.io.output.ProxyOutputStream {

    // ========== ПОЛЯ ==========
    private final java.io.Serializable tag;

    // ========== МЕТОДЫ ==========

    public TaggedOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ProxyOutputStream.<init>, java.util.UUID.randomUUID
        // Доступ к полям: org.apache.commons.io.output.TaggedOutputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCauseOf(java.lang.Exception arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.TaggedIOException.isTaggedWith
        // Доступ к полям: org.apache.commons.io.output.TaggedOutputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void throwIfCauseOf(java.lang.Exception arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.TaggedIOException.throwCauseIfTaggedWith
        // Доступ к полям: org.apache.commons.io.output.TaggedOutputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleIOException(java.io.IOException arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.TaggedIOException.<init>
        // Доступ к полям: org.apache.commons.io.output.TaggedOutputStream.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
