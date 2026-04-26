package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/TextIO$ShortReaderWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextIO$ShortReaderWrapper implements it.unimi.dsi.fastutil.shorts.ShortIterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader reader;
    private boolean toAdvance;
    private java.lang.String s;
    private short next;

    // ========== МЕТОДЫ ==========

    public TextIO$ShortReaderWrapper(java.io.BufferedReader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.RuntimeException.<init>, java.lang.String.trim, java.lang.Short.parseShort
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.s, it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.reader, it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$ShortReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
