package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/BloomFilter$SerialForm.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BloomFilter$SerialForm implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final long[] data;
    final int numHashFunctions;
    final com.google.common.hash.Funnel funnel;
    final com.google.common.hash.BloomFilter$Strategy strategy;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    BloomFilter$SerialForm(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.google.common.hash.BloomFilter.access$000, com.google.common.hash.BloomFilter.access$100, com.google.common.hash.BloomFilter.access$200, com.google.common.hash.BloomFilter.access$300
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies$BitArray.data, com.google.common.hash.BloomFilter$SerialForm.data, com.google.common.hash.BloomFilter$SerialForm.numHashFunctions, com.google.common.hash.BloomFilter$SerialForm.funnel, com.google.common.hash.BloomFilter$SerialForm.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object readResolve() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.hash.BloomFilterStrategies$BitArray.<init>, com.google.common.hash.BloomFilter.<init>
        // Доступ к полям: com.google.common.hash.BloomFilter$SerialForm.data, com.google.common.hash.BloomFilter$SerialForm.numHashFunctions, com.google.common.hash.BloomFilter$SerialForm.funnel, com.google.common.hash.BloomFilter$SerialForm.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
