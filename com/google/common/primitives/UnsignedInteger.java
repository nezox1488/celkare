package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/UnsignedInteger.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class UnsignedInteger extends java.lang.Number implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final com.google.common.primitives.UnsignedInteger ZERO;
    public static final com.google.common.primitives.UnsignedInteger ONE;
    public static final com.google.common.primitives.UnsignedInteger MAX_VALUE;
    private final int value;

    // ========== МЕТОДЫ ==========

    private UnsignedInteger(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Number.<init>
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.primitives.UnsignedInteger fromIntBits(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedInteger valueOf(long arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "value (%s) is outside the rang..."
        // Числовые константы: 4294967295
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.primitives.UnsignedInteger.fromIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedInteger valueOf(java.math.BigInteger arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "value (%s) is outside the rang..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.math.BigInteger.signum, java.math.BigInteger.bitLength, com.google.common.base.Preconditions.checkArgument, java.math.BigInteger.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedInteger valueOf(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.primitives.UnsignedInteger valueOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedInts.parseUnsignedInt, com.google.common.primitives.UnsignedInteger.fromIntBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedInteger plus(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInteger.fromIntBits
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedInteger minus(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInteger.fromIntBits
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedInteger times(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInteger.fromIntBits
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedInteger dividedBy(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInts.divide, com.google.common.primitives.UnsignedInteger.fromIntBits
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.primitives.UnsignedInteger mod(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInts.remainder, com.google.common.primitives.UnsignedInteger.fromIntBits
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int intValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toLong
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.math.BigInteger bigIntegerValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.longValue, java.math.BigInteger.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.google.common.primitives.UnsignedInteger arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.primitives.UnsignedInts.compare
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toString
        // Доступ к полям: com.google.common.primitives.UnsignedInteger.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.primitives.UnsignedInteger.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
