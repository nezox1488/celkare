package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/BloomFilter$Strategy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface BloomFilter$Strategy implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public abstract boolean put(java.lang.Object arg0, com.google.common.hash.Funnel arg1, int arg2, com.google.common.hash.BloomFilterStrategies$BitArray arg3);

    public abstract boolean mightContain(java.lang.Object arg0, com.google.common.hash.Funnel arg1, int arg2, com.google.common.hash.BloomFilterStrategies$BitArray arg3);

    public abstract int ordinal();

}
