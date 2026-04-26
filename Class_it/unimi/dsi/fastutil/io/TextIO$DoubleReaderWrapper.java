package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/TextIO$DoubleReaderWrapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextIO$DoubleReaderWrapper implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader reader;
    private boolean toAdvance;
    private java.lang.String s;
    private double next;

    // ========== МЕТОДЫ ==========

    public TextIO$DoubleReaderWrapper(java.io.BufferedReader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.BufferedReader.readLine, java.lang.RuntimeException.<init>, java.lang.String.trim, java.lang.Double.parseDouble
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.s, it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.reader, it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.toAdvance, it.unimi.dsi.fastutil.io.TextIO$DoubleReaderWrapper.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
