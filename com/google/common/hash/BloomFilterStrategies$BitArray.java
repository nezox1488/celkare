package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/BloomFilterStrategies$BitArray.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BloomFilterStrategies$BitArray {

    // ========== ПОЛЯ ==========
    final long[] data;
    long bitCount;

    // ========== МЕТОДЫ ==========

    BloomFilterStrategies$BitArray(long arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 64
        // Вызовы методов: com.google.common.math.LongMath.divide, com.google.common.primitives.Ints.checkedCast, com.google.common.hash.BloomFilterStrategies$BitArray.<init>
        // Доступ к полям: java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BloomFilterStrategies$BitArray(long[] arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "data length is zero!"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkArgument, java.lang.Long.bitCount
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data, com.google.common.hash.BloomFilterStrategies$BitArray.bitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean set(long arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.hash.BloomFilterStrategies$BitArray.get
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data, com.google.common.hash.BloomFilterStrategies$BitArray.bitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean get(long arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long bitSize() {
        // Байткод инструкций: 7
        // Числовые константы: 64
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long bitCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.bitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    com.google.common.hash.BloomFilterStrategies$BitArray copy() {
        // Байткод инструкций: 8
        // Вызовы методов: [J.clone, com.google.common.hash.BloomFilterStrategies$BitArray.<init>
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void putAll(com.google.common.hash.BloomFilterStrategies$BitArray arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "BitArrays must be of equal len..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, java.lang.Long.bitCount и другие...
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data, com.google.common.hash.BloomFilterStrategies$BitArray.bitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.equals
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
