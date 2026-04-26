package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Booleans.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Booleans {

    // ========== МЕТОДЫ ==========

    private Booleans() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Comparator trueFirst() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Booleans$BooleanComparator.TRUE_FIRST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator falseFirst() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Booleans$BooleanComparator.FALSE_FIRST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int hashCode(boolean arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(boolean arg0, boolean arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(boolean[] arg0, boolean arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(boolean[] arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Booleans.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(boolean[] arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(boolean[] arg0, boolean[] arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "array", "target"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(boolean[] arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Booleans.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(boolean[] arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean[] concat(boolean[][] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[] ensureCapacity(boolean[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid minLength: %s", "Invalid padding: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.String arg0, boolean[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Booleans$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.primitives.Booleans$BooleanArrayAsList.toBooleanArray, java.util.Collection.toArray, com.google.common.base.Preconditions.checkNotNull, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(boolean[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, com.google.common.primitives.Booleans$BooleanArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int countTrue(boolean[] arg0) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(boolean[] arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Booleans.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(boolean[] arg0, boolean arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Booleans.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
