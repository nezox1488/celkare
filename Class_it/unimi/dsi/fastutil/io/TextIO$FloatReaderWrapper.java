package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/TextIO$FloatReaderWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextIO$FloatReaderWrapper implements it.unimi.dsi.fastutil.floats.FloatIterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader reader;
    private boolean toAdvance;
    private java.lang.String s;
    private float next;

    // ========== МЕТОДЫ ==========

    public TextIO$FloatReaderWrapper(java.io.BufferedReader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.RuntimeException.<init>, java.lang.String.trim, java.lang.Float.parseFloat
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.s, it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.reader, it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$FloatReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
