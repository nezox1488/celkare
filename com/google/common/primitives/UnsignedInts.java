package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedInts.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsignedInts {

    // ========== ПОЛЯ ==========
    static final long INT_MASK = 4294967295;

    // ========== МЕТОДЫ ==========

    private UnsignedInts() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int flip(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: -2147483648
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.UnsignedInts.flip, com.google.common.primitives.Ints.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long toLong(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int checkedCast(long arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "out of range: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int saturatedCast(long arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 4294967296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int min(int[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedInts.flip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int max(int[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedInts.flip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String join(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 46
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, com.google.common.primitives.UnsignedInts.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.UnsignedInts$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int divide(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int remainder(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int decode(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Error parsing value: "
        // Вызовы методов: com.google.common.primitives.ParseRequest.fromString, com.google.common.primitives.UnsignedInts.parseUnsignedInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.primitives.ParseRequest.rawValue, com.google.common.primitives.ParseRequest.radix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int parseUnsignedInt(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInts.parseUnsignedInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int parseUnsignedInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Input ", " in base ", " is not in the range of an uns..."
        // Числовые константы: 4294967295
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Long.parseLong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toString(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 4294967295
        // Вызовы методов: java.lang.Long.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
