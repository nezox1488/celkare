package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/Strings.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Strings {

    // ========== ПОЛЯ ==========
    public static final java.lang.String EMPTY = "";
    public static final java.lang.String LINE_SEPARATOR;

    // ========== МЕТОДЫ ==========

    private Strings() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String dquote(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isBlank(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isEmpty(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNotBlank(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isBlank
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNotEmpty(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String quote(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toRootUpperCase(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.toUpperCase
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String trimToNull(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.trim, org.apache.logging.log4j.util.Strings.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.Iterable arg0, char arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Iterable.iterator, org.apache.logging.log4j.util.Strings.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.util.Iterator arg0, char arg1) {
        // Байткод инструкций: 55
        // Строковые константы: ""
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Objects.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
