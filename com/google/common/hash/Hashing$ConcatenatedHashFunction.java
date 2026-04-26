package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Hashing$ConcatenatedHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Hashing$ConcatenatedHashFunction extends com.google.common.hash.AbstractCompositeHashFunction {

    // ========== ПОЛЯ ==========
    private final int bits;

    // ========== МЕТОДЫ ==========

    private Hashing$ConcatenatedHashFunction(com.google.common.hash.HashFunction[] arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "the number of bits (%s) in has..."
        // Вызовы методов: com.google.common.hash.AbstractCompositeHashFunction.<init>, com.google.common.hash.HashFunction.bits, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.hash.Hashing$ConcatenatedHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.hash.HashCode makeHash(com.google.common.hash.Hasher[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.hash.Hasher.hash, com.google.common.hash.HashCode.bits, com.google.common.hash.HashCode.writeBytesTo, com.google.common.hash.HashCode.fromBytesNoCopy
        // Доступ к полям: com.google.common.hash.Hashing$ConcatenatedHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int bits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.Hashing$ConcatenatedHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.equals
        // Доступ к полям: com.google.common.hash.Hashing$ConcatenatedHashFunction.functions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: com.google.common.hash.Hashing$ConcatenatedHashFunction.functions, com.google.common.hash.Hashing$ConcatenatedHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Hashing$ConcatenatedHashFunction(com.google.common.hash.HashFunction[] arg0, com.google.common.hash.Hashing$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Hashing$ConcatenatedHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
