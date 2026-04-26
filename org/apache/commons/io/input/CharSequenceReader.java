package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/CharSequenceReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharSequenceReader extends java.io.Reader implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3724187752191401220;
    private final java.lang.CharSequence charSequence;
    private int idx;
    private int mark;

    // ========== МЕТОДЫ ==========

    public CharSequenceReader(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: java.io.Reader.<init>
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.idx, org.apache.commons.io.input.CharSequenceReader.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mark(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.idx, org.apache.commons.io.input.CharSequenceReader.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.idx, org.apache.commons.io.input.CharSequenceReader.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "Character array is missing", "Array Size=", ", offset=" и еще 1
        // Вызовы методов: java.lang.CharSequence.length, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.idx, org.apache.commons.io.input.CharSequenceReader.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.mark, org.apache.commons.io.input.CharSequenceReader.idx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Number of characters to skip i..."
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.length
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.idx, org.apache.commons.io.input.CharSequenceReader.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CharSequence.toString
        // Доступ к полям: org.apache.commons.io.input.CharSequenceReader.charSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
