package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Shorts.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Shorts {

    // ========== ПОЛЯ ==========
    public static final int BYTES = 2;
    public static final short MAX_POWER_OF_TWO = 16384;

    // ========== МЕТОДЫ ==========

    private Shorts() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int hashCode(short arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short checkedCast(long arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Out of range: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short saturatedCast(long arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 32767, -32768
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(short arg0, short arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(short[] arg0, short arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOf(short[] arg0, short arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Shorts.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOf(short[] arg0, short arg1, int arg2, int arg3) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(short[] arg0, short[] arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "array", "target"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(short[] arg0, short arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Shorts.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOf(short[] arg0, short arg1, int arg2, int arg3) {
        // Байткод инструкций: 21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short min(short[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short max(short[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short constrainToRange(short arg0, short arg1, short arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "min (%s) must be less than or ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short[] concat(short[][] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(short arg0) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short fromByteArray(byte[] arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "array too small: %s < %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.Shorts.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short fromBytes(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.base.Converter stringConverter() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Shorts$ShortConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[] ensureCapacity(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid minLength: %s", "Invalid padding: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String join(java.lang.String arg0, short[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Comparator lexicographicalComparator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.primitives.Shorts$LexicographicalComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.primitives.Shorts$ShortArrayAsList.toShortArray, java.util.Collection.toArray, com.google.common.base.Preconditions.checkNotNull, java.lang.Number.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(short[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, com.google.common.primitives.Shorts$ShortArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(short[] arg0, short arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Shorts.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(short[] arg0, short arg1, int arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Shorts.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
