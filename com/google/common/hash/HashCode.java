package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashCode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class HashCode {

    // ========== ПОЛЯ ==========
    private static final char[] hexDigits;

    // ========== МЕТОДЫ ==========

    HashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int bits();

    public abstract int asInt();

    public abstract long asLong();

    public abstract long padToLong();

    public abstract byte[] asBytes();

    public int writeBytesTo(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.hash.HashCode.bits, com.google.common.primitives.Ints.min, com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.hash.HashCode.writeBytesToImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract void writeBytesToImpl(byte[] arg0, int arg1, int arg2);

    byte[] getBytesInternal() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.hash.HashCode.asBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract boolean equalsSameBits(com.google.common.hash.HashCode arg0);

    public static com.google.common.hash.HashCode fromInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.HashCode$IntHashCode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashCode fromLong(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.HashCode$LongHashCode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashCode fromBytes(byte[] arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "A HashCode must contain at lea..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, [B.clone, com.google.common.hash.HashCode.fromBytesNoCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.hash.HashCode fromBytesNoCopy(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.HashCode$BytesHashCode.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashCode fromString(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "input string (%s) must have at...", "input string (%s) must have an..."
        // Вызовы методов: java.lang.String.length, com.google.common.base.Preconditions.checkArgument, java.lang.String.charAt, com.google.common.hash.HashCode.decode, com.google.common.hash.HashCode.fromBytesNoCopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int decode(char arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Illegal hexadecimal character:..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.hash.HashCode.bits, com.google.common.hash.HashCode.equalsSameBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.hash.HashCode.bits, com.google.common.hash.HashCode.asInt, com.google.common.hash.HashCode.getBytesInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.hash.HashCode.getBytesInternal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.HashCode.hexDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
