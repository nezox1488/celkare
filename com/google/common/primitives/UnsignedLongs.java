package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedLongs.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsignedLongs {

    // ========== ПОЛЯ ==========
    public static final long MAX_VALUE = -1;
    private static final long[] maxValueDivs;
    private static final int[] maxValueMods;
    private static final int[] maxSafeDigits;

    // ========== МЕТОДЫ ==========

    private UnsignedLongs() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long flip(long arg0) {
        // Байткод инструкций: 4
        // Числовые константы: -9223372036854775808
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int compare(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.flip, com.google.common.primitives.Longs.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long min(long[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedLongs.flip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long max(long[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedLongs.flip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.lang.String join(java.lang.String arg0, long[] arg1) {
        // Байткод инструкций: 46
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, com.google.common.primitives.UnsignedLongs.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.UnsignedLongs$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long divide(long arg0, long arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long remainder(long arg0, long arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.compare и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long parseUnsignedLong(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.parseUnsignedLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long decode(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Error parsing value: "
        // Вызовы методов: com.google.common.primitives.ParseRequest.fromString, com.google.common.primitives.UnsignedLongs.parseUnsignedLong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.primitives.ParseRequest.rawValue, com.google.common.primitives.ParseRequest.radix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long parseUnsignedLong(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 96
        // Строковые константы: "empty string", "illegal radix: ", "Too large for unsigned long: "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.NumberFormatException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.primitives.UnsignedLongs.maxSafeDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static boolean overflowInParse(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Доступ к полям: com.google.common.primitives.UnsignedLongs.maxValueDivs, com.google.common.primitives.UnsignedLongs.maxValueMods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(long arg0, int arg1) {
        // Байткод инструкций: 141
        // Строковые константы: "radix (%s) must be between Cha...", "0"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Long.toString, java.lang.Integer.numberOfTrailingZeros, java.lang.Character.forDigit, com.google.common.primitives.UnsignedLongs.divide и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
