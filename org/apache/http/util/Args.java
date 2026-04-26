package org.apache.http.util;

// Декомпилировано с демаппингом из: org/apache/http/util/Args.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Args {

    // ========== МЕТОДЫ ==========

    public Args() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(boolean arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(boolean arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object notNull(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: " may not be null"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notEmpty(java.lang.CharSequence arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: " may not be null", " may not be empty"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.http.util.TextUtils.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence notBlank(java.lang.CharSequence arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: " may not be null", " may not be blank"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.http.util.TextUtils.isBlank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection notEmpty(java.util.Collection arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: " may not be null", " may not be empty"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.util.Collection.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int positive(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: " may not be negative or zero"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long positive(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: " may not be negative or zero"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int notNegative(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Строковые константы: " may not be negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long notNegative(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: " may not be negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
