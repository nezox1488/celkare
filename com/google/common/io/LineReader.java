package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/LineReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LineReader {

    // ========== ПОЛЯ ==========
    private final java.lang.Readable readable;
    private final java.io.Reader reader;
    private final java.nio.CharBuffer cbuf;
    private final char[] buf;
    private final java.util.Queue lines;
    private final com.google.common.io.LineBuffer lineBuf;

    // ========== МЕТОДЫ ==========

    public LineReader(java.lang.Readable arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.<init>, com.google.common.io.CharStreams.createBuffer, java.nio.CharBuffer.array, java.util.LinkedList.<init>, com.google.common.io.LineReader$1.<init>
        // Доступ к полям: com.google.common.io.LineReader.cbuf, com.google.common.io.LineReader.buf, com.google.common.io.LineReader.lines, com.google.common.io.LineReader.lineBuf, com.google.common.io.LineReader.readable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Queue.peek, java.nio.CharBuffer.clear, java.io.Reader.read, java.lang.Readable.read, com.google.common.io.LineBuffer.finish и другие...
        // Доступ к полям: com.google.common.io.LineReader.lines, com.google.common.io.LineReader.cbuf, com.google.common.io.LineReader.reader, com.google.common.io.LineReader.buf, com.google.common.io.LineReader.readable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Queue access$000(com.google.common.io.LineReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.LineReader.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
