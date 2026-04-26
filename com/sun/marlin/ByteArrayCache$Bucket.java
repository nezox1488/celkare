package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/ByteArrayCache$Bucket.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class ByteArrayCache$Bucket {

    // ========== ПОЛЯ ==========
    private int tail;
    private final int arraySize;
    private final boolean clean;
    private final byte[][] arrays;
    private final com.sun.marlin.ArrayCacheConst$BucketStats stats;

    // ========== МЕТОДЫ ==========

    ByteArrayCache$Bucket(boolean arg0, int arg1, int arg2, com.sun.marlin.ArrayCacheConst$BucketStats arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.marlin.ByteArrayCache$Bucket.tail, com.sun.marlin.ByteArrayCache$Bucket.arraySize, com.sun.marlin.ByteArrayCache$Bucket.clean, com.sun.marlin.ByteArrayCache$Bucket.stats, com.sun.marlin.ByteArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getArray() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.marlin.ByteArrayCache.createArray
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.ByteArrayCache$Bucket.stats, com.sun.marlin.ArrayCacheConst$BucketStats.getOp, com.sun.marlin.ByteArrayCache$Bucket.tail, com.sun.marlin.ByteArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void putArray(byte[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.marlin.ByteArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.ArrayCacheConst$BucketStats.updateMaxSize и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.ByteArrayCache$Bucket.arraySize, com.sun.marlin.ByteArrayCache$Bucket.clean, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.ByteArrayCache$Bucket.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
