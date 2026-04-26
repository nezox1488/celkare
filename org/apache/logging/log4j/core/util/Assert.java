package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/Assert.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Assert {

    // ========== МЕТОДЫ ==========

    private Assert() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isEmpty(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Object.getClass, java.lang.Class.isArray, java.util.Collection.isEmpty, java.util.Map.isEmpty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isNonEmpty(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.util.Assert.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Object requireNonEmpty(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.util.Assert.requireNonEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object requireNonEmpty(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.util.Assert.isEmpty, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int valueIsAtLeast(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "Value should be at least ", " but was "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
