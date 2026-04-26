package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharStreams.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CharStreams {

    // ========== МЕТОДЫ ==========

    static java.nio.CharBuffer createBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.nio.CharBuffer.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CharStreams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long copy(java.lang.Readable arg0, java.lang.Appendable arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.CharStreams.createBuffer, java.lang.Readable.read, java.nio.CharBuffer.flip, java.lang.Appendable.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String toString(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.CharStreams.toStringBuilder, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder toStringBuilder(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.io.CharStreams.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.ArrayList.<init>, com.google.common.io.LineReader.<init>, com.google.common.io.LineReader.readLine, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object readLines(java.lang.Readable arg0, com.google.common.io.LineProcessor arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.LineReader.<init>, com.google.common.io.LineReader.readLine, com.google.common.io.LineProcessor.processLine, com.google.common.io.LineProcessor.getResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long exhaust(java.lang.Readable arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: com.google.common.io.CharStreams.createBuffer, java.lang.Readable.read, java.nio.CharBuffer.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void skipFully(java.io.Reader arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.Reader.skip, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.Writer nullWriter() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.io.CharStreams$NullWriter.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.Writer asWriter(java.lang.Appendable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.AppendableWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
