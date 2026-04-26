package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ObjectUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ObjectUtil {

    // ========== МЕТОДЫ ==========

    private ObjectUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object checkNotNull(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int checkPositive(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: ": ", " (expected: > 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long checkPositive(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: ": ", " (expected: > 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int checkPositiveOrZero(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: ": ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long checkPositiveOrZero(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: ": ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.Object[] checkNonEmpty(java.lang.Object[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: ".length"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.ObjectUtil.checkPositive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection checkNonEmpty(java.util.Collection arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: ".size"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collection.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int intValue(java.lang.Integer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long longValue(java.lang.Long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
