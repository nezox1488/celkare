package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedLong.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsignedLong extends java.lang.Number implements java.lang.Comparable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long UNSIGNED_MASK = 9223372036854775807;
    public static final com.google.common.primitives.UnsignedLong ZERO;
    public static final com.google.common.primitives.UnsignedLong ONE;
    public static final com.google.common.primitives.UnsignedLong MAX_VALUE;
    private final long value;

    // ========== МЕТОДЫ ==========

    private UnsignedLong(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Number.<init>
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.primitives.UnsignedLong fromLongBits(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedLong.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedLong valueOf(long arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "value (%s) is outside the rang..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedLong.fromLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedLong valueOf(java.math.BigInteger arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "value (%s) is outside the rang..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.math.BigInteger.signum, java.math.BigInteger.bitLength, com.google.common.base.Preconditions.checkArgument, java.math.BigInteger.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedLong valueOf(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedLong.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedLong valueOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.parseUnsignedLong, com.google.common.primitives.UnsignedLong.fromLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedLong plus(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLong.fromLongBits
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedLong minus(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLong.fromLongBits
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedLong times(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLong.fromLongBits
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedLong dividedBy(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLongs.divide, com.google.common.primitives.UnsignedLong.fromLongBits
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedLong mod(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLongs.remainder, com.google.common.primitives.UnsignedLong.fromLongBits
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 18
        // Числовые константы: 9223372036854775807, 9.223372E18
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 18
        // Числовые константы: 9223372036854775807, 9.223372036854776E18
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.math.BigInteger bigIntegerValue() {
        // Байткод инструкций: 18
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.math.BigInteger.valueOf, java.math.BigInteger.setBit
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.google.common.primitives.UnsignedLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedLongs.compare
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.Longs.hashCode
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.toString
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedLongs.toString
        // Доступ к полям: com.google.common.primitives.UnsignedLong.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedLong.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
