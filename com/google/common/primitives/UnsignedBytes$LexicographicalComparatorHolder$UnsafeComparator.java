package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final enum UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator extends java.lang.Enum implements java.util.Comparator {

    // ========== ПОЛЯ ==========
    public static final com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator INSTANCE;
    static final boolean BIG_ENDIAN;
    static final sun.misc.Unsafe theUnsafe;
    static final int BYTE_ARRAY_BASE_OFFSET;
    private static final com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator;.clone
        // Доступ к полям: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static sun.misc.Unsafe getUnsafe() {
        // Байткод инструкций: 23
        // Строковые константы: "Could not initialize intrinsic..."
        // Вызовы методов: sun.misc.Unsafe.getUnsafe, com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator$1.<init>, java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 102
        // Числовые константы: 255, 255
        // Вызовы методов: java.lang.Math.min, sun.misc.Unsafe.getLong, com.google.common.primitives.UnsignedLongs.compare, java.lang.Long.numberOfTrailingZeros, com.google.common.primitives.UnsignedBytes.compare и другие...
        // Доступ к полям: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.theUnsafe, com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.BYTE_ARRAY_BASE_OFFSET, com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "UnsignedBytes.lexicographicalC..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
