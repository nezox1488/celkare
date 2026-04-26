package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/TextIO$ByteReaderWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextIO$ByteReaderWrapper implements it.unimi.dsi.fastutil.bytes.ByteIterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader reader;
    private boolean toAdvance;
    private java.lang.String s;
    private byte next;

    // ========== МЕТОДЫ ==========

    public TextIO$ByteReaderWrapper(java.io.BufferedReader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.RuntimeException.<init>, java.lang.String.trim, java.lang.Byte.parseByte
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.s, it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.reader, it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ByteReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
