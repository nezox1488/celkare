package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/LineIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LineIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.io.BufferedReader bufferedReader;
    private java.lang.String cachedLine;
    private boolean finished;

    // ========== МЕТОДЫ ==========

    public LineIterator(java.io.Reader arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 30
        // Строковые константы: "Reader must not be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.io.BufferedReader.<init>
        // Доступ к полям: org.apache.commons.io.LineIterator.finished, org.apache.commons.io.LineIterator.bufferedReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 46
        // Вызовы методов: java.io.BufferedReader.readLine, org.apache.commons.io.LineIterator.isValidLine, org.apache.commons.io.LineIterator.close, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.commons.io.LineIterator.cachedLine, org.apache.commons.io.LineIterator.finished, org.apache.commons.io.LineIterator.bufferedReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isValidLine(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.LineIterator.nextLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextLine() {
        // Байткод инструкций: 17
        // Строковые константы: "No more lines"
        // Вызовы методов: org.apache.commons.io.LineIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.commons.io.LineIterator.cachedLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.IOUtils.closeQuietly
        // Доступ к полям: org.apache.commons.io.LineIterator.finished, org.apache.commons.io.LineIterator.bufferedReader, org.apache.commons.io.LineIterator.cachedLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "Remove unsupported on LineIter..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(org.apache.commons.io.LineIterator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.LineIterator.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.io.LineIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
