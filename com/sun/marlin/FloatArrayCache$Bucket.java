package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/FloatArrayCache$Bucket.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class FloatArrayCache$Bucket {

    // ========== ПОЛЯ ==========
    private int tail;
    private final int arraySize;
    private final boolean clean;
    private final float[][] arrays;
    private final com.sun.marlin.ArrayCacheConst$BucketStats stats;

    // ========== МЕТОДЫ ==========

    FloatArrayCache$Bucket(boolean arg0, int arg1, int arg2, com.sun.marlin.ArrayCacheConst$BucketStats arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.marlin.FloatArrayCache$Bucket.tail, com.sun.marlin.FloatArrayCache$Bucket.arraySize, com.sun.marlin.FloatArrayCache$Bucket.clean, com.sun.marlin.FloatArrayCache$Bucket.stats, com.sun.marlin.FloatArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    float[] getArray() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.marlin.FloatArrayCache.createArray
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.FloatArrayCache$Bucket.stats, com.sun.marlin.ArrayCacheConst$BucketStats.getOp, com.sun.marlin.FloatArrayCache$Bucket.tail, com.sun.marlin.FloatArrayCache$Bucket.arrays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void putArray(float[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.marlin.FloatArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.ArrayCacheConst$BucketStats.updateMaxSize и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.FloatArrayCache$Bucket.arraySize, com.sun.marlin.FloatArrayCache$Bucket.clean, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.FloatArrayCache$Bucket.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
