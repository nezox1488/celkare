package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Murmur3_32HashFunction$Murmur3_32Hasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Murmur3_32HashFunction$Murmur3_32Hasher extends com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher {

    // ========== ПОЛЯ ==========
    private static final int CHUNK_SIZE = 4;
    private int field32;
    private int length;

    // ========== МЕТОДЫ ==========

    Murmur3_32HashFunction$Murmur3_32Hasher(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.<init>
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.h1, com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void process(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.getInt, com.google.common.hash.Murmur3_32HashFunction.access$000, com.google.common.hash.Murmur3_32HashFunction.access$100
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.h1, com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void processRemaining(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get, com.google.common.primitives.UnsignedBytes.toInt, com.google.common.hash.Murmur3_32HashFunction.access$000
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.length, com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.h1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode makeHash() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.access$200
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.h1, com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
