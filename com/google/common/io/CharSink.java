package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSink.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CharSink {

    // ========== МЕТОДЫ ==========

    protected CharSink() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.io.Writer openStream() throws java.io.IOException;

    public java.io.Writer openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.CharSink.openStream, java.io.BufferedWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSink.openStream, com.google.common.io.Closer.register, java.io.Writer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLines(java.lang.Iterable arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Строковые константы: "line.separator"
        // Вызовы методов: java.lang.System.getProperty, com.google.common.io.CharSink.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLines(java.lang.Iterable arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSink.openBufferedStream, com.google.common.io.Closer.register, java.lang.Iterable.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long writeFrom(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.CharSink.openStream, com.google.common.io.Closer.register, com.google.common.io.CharStreams.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
