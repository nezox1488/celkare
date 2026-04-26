package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/Rfc3492Idn.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Rfc3492Idn implements org.apache.http.client.utils.Idn {

    // ========== ПОЛЯ ==========
    private static final int base = 36;
    private static final int tmin = 1;
    private static final int tmax = 26;
    private static final int skew = 38;
    private static final int damp = 700;
    private static final int initial_bias = 72;
    private static final int initial_n = 128;
    private static final char delimiter = 45;
    private static final java.lang.String ACE_PREFIX = "xn--";

    // ========== МЕТОДЫ ==========

    public Rfc3492Idn() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int adapt(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 47
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int digit(char arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "illegal digit: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toUnicode(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Строковые константы: ".", "xn--"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String decode(java.lang.String arg0) {
        // Байткод инструкций: 150
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.lastIndexOf, java.lang.String.subSequence, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
