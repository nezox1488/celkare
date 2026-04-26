package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Longs.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Longs {

    // ========== ПОЛЯ ==========
    public static final int BYTES = 8;
    public static final long MAX_POWER_OF_TWO = 4611686018427387904;
    private static final byte[] asciiDigits;

    // ========== МЕТОДЫ ==========

    private Longs() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int hashCode(long arg0) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(long arg0, long arg1) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(long[] arg0, long arg1) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(long[] arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Longs.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(long[] arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(long[] arg0, long[] arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "array", "target"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(long[] arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Longs.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(long[] arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long min(long[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long max(long[] arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long constrainToRange(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "min (%s) must be less than or ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Math.max, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long[] concat(long[][] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(long arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 255
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long fromByteArray(byte[] arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "array too small: %s < %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Longs.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long fromBytes(byte arg0, byte arg1, byte arg2, byte arg3, byte arg4, byte arg5, byte arg6, byte arg7) {
        // Байткод инструкций: 54
        // Числовые константы: 255, 255, 255, 255, 255 и еще 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static byte[] createAsciiDigits() {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int digit(char arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.primitives.Longs.asciiDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Long tryParse(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.Longs.tryParse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Long tryParse(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 141
        // Строковые константы: "radix must be between MIN_RADI..."
        // Числовые константы: -9223372036854775808, -9223372036854775808, -9223372036854775808
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Converter stringConverter() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Longs$LongConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] ensureCapacity(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid minLength: %s", "Invalid padding: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.String arg0, long[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Longs$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.primitives.Longs$LongArrayAsList.toLongArray, java.util.Collection.toArray, com.google.common.base.Preconditions.checkNotNull, java.lang.Number.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(long[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, com.google.common.primitives.Longs$LongArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(long[] arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Longs.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(long[] arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Longs.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
