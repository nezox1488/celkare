package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/AppendableCharSequence.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class AppendableCharSequence implements java.lang.CharSequence, java.lang.Appendable {

    // ========== ПОЛЯ ==========
    private char[] chars;
    private int pos;

    // ========== МЕТОДЫ ==========

    public AppendableCharSequence(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "length: ", " (length: >= 1)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private AppendableCharSequence(char[] arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "length: ", " (length: >= 1)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars, io.netty.util.internal.AppendableCharSequence.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.pos, io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char charAtUnsafe(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public io.netty.util.internal.AppendableCharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Arrays.copyOfRange, io.netty.util.internal.AppendableCharSequence.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.internal.AppendableCharSequence append(char arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.pos, io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.internal.AppendableCharSequence append(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.internal.AppendableCharSequence.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.internal.AppendableCharSequence append(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IndexOutOfBoundsException.<init>, io.netty.util.internal.AppendableCharSequence.expand, java.lang.System.arraycopy, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars, io.netty.util.internal.AppendableCharSequence.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars, io.netty.util.internal.AppendableCharSequence.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String substring(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.lang.String.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.pos, io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String subStringUnsafe(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: io.netty.util.internal.AppendableCharSequence.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char[] expand(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
