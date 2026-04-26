package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashCode$IntHashCode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class HashCode$IntHashCode extends com.google.common.hash.HashCode implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final int hash;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    HashCode$IntHashCode(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.HashCode.<init>
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bits() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] asBytes() {
        // Байткод инструкций: 33
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int asInt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long asLong() {
        // Байткод инструкций: 5
        // Строковые константы: "this HashCode only has 32 bits..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long padToLong() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.UnsignedInts.toLong
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void writeBytesToImpl(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean equalsSameBits(com.google.common.hash.HashCode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.HashCode.asInt
        // Доступ к полям: com.google.common.hash.HashCode$IntHashCode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
