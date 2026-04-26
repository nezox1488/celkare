package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Murmur3_128HashFunction$Murmur3_128Hasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Murmur3_128HashFunction$Murmur3_128Hasher extends com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher {

    // ========== ПОЛЯ ==========
    private static final int CHUNK_SIZE = 16;
    private static final long C1 = -8663945395140668459;
    private static final long C2 = 5545529020109919103;
    private long field32;
    private long field33;
    private int length;

    // ========== МЕТОДЫ ==========

    Murmur3_128HashFunction$Murmur3_128Hasher(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction$AbstractStreamingHasher.<init>
        // Доступ к полям: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h1, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h2, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void process(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.getLong, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.bmix64
        // Доступ к полям: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bmix64(long arg0, long arg1) {
        // Байткод инструкций: 57
        // Числовые константы: 5, 1390208809, 5, 944331445
        // Вызовы методов: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.mixK1, java.lang.Long.rotateLeft, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.mixK2 и другие...
        // Доступ к полям: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h1, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void processRemaining(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 194
        // Строковые константы: "Should never get here."
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.get, com.google.common.primitives.UnsignedBytes.toInt, java.nio.ByteBuffer.getLong, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.length, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h1, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode makeHash() {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.fmix64, java.nio.ByteBuffer.wrap, java.nio.ByteBuffer.order, java.nio.ByteBuffer.putLong, java.nio.ByteBuffer.array и другие...
        // Доступ к полям: com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h1, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.length, com.google.common.hash.Murmur3_128HashFunction$Murmur3_128Hasher.h2, java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long fmix64(long arg0) {
        // Байткод инструкций: 28
        // Числовые константы: -49064778989728563, -4265267296055464877
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long mixK1(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: -8663945395140668459, 5545529020109919103
        // Вызовы методов: java.lang.Long.rotateLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long mixK2(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 5545529020109919103, -8663945395140668459
        // Вызовы методов: java.lang.Long.rotateLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
