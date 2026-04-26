package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedBytes.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsignedBytes {

    // ========== ПОЛЯ ==========
    public static final byte MAX_POWER_OF_TWO = -128;
    public static final byte MAX_VALUE = -1;
    private static final int UNSIGNED_MASK = 255;

    // ========== МЕТОДЫ ==========

    private UnsignedBytes() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int toInt(byte arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte checkedCast(long arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "out of range: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte saturatedCast(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.primitives.UnsignedBytes.toInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.UnsignedBytes.toInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte min(byte[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedBytes.toInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte max(byte[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedBytes.toInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toString(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedBytes.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(byte arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "radix (%s) must be between Cha..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedBytes.toInt, java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte parseUnsignedByte(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedBytes.parseUnsignedByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte parseUnsignedByte(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "out of range: "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Integer.parseInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String join(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 49
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.StringBuilder.<init>, com.google.common.primitives.UnsignedBytes.toInt, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder.BEST_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Comparator lexicographicalComparatorJavaImpl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
