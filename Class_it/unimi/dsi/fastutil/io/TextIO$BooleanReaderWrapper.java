package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/TextIO$BooleanReaderWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextIO$BooleanReaderWrapper implements it.unimi.dsi.fastutil.booleans.BooleanIterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader reader;
    private boolean toAdvance;
    private java.lang.String s;
    private boolean next;

    // ========== МЕТОДЫ ==========

    public TextIO$BooleanReaderWrapper(java.io.BufferedReader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.RuntimeException.<init>, java.lang.String.trim, java.lang.Boolean.parseBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.s, it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.reader, it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$BooleanReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
