package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/BitStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class BitStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;
    private long bitCache;
    private int bitCacheSize;
    private static final int[] MASKS;

    // ========== МЕТОДЫ ==========

    BitStream(java.io.InputStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BitStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean fillCache() throws java.io.IOException {
        // Байткод инструкций: 39
        // Числовые константы: -1
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BitStream.bitCacheSize, org.apache.commons.compress.archivers.zip.BitStream.in, org.apache.commons.compress.archivers.zip.BitStream.bitCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int nextBit() throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.archivers.zip.BitStream.fillCache
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BitStream.bitCacheSize, org.apache.commons.compress.archivers.zip.BitStream.bitCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int nextBits(int arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.commons.compress.archivers.zip.BitStream.fillCache
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BitStream.bitCacheSize, org.apache.commons.compress.archivers.zip.BitStream.bitCache, org.apache.commons.compress.archivers.zip.BitStream.MASKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int nextByte() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.BitStream.nextBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
