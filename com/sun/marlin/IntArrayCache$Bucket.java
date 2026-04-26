package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/IntArrayCache$Bucket.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class IntArrayCache$Bucket {

    // ========== ПОЛЯ ==========
    private int tail;
    private final int arraySize;
    private final boolean clean;
    private final int[][] arrays;
    private final com.sun.marlin.ArrayCacheConst$BucketStats stats;

    // ========== МЕТОДЫ ==========

    IntArrayCache$Bucket(boolean arg0, int arg1, int arg2, com.sun.marlin.ArrayCacheConst$BucketStats arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.marlin.IntArrayCache$Bucket.tail, com.sun.marlin.IntArrayCache$Bucket.arraySize, com.sun.marlin.IntArrayCache$Bucket.clean, com.sun.marlin.IntArrayCache$Bucket.stats, com.sun.marlin.IntArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int[] getArray() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.marlin.IntArrayCache.createArray
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.IntArrayCache$Bucket.stats, com.sun.marlin.ArrayCacheConst$BucketStats.getOp, com.sun.marlin.IntArrayCache$Bucket.tail, com.sun.marlin.IntArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void putArray(int[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.marlin.IntArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.ArrayCacheConst$BucketStats.updateMaxSize и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.IntArrayCache$Bucket.arraySize, com.sun.marlin.IntArrayCache$Bucket.clean, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.IntArrayCache$Bucket.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
