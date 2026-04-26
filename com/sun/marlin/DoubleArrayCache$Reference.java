package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/DoubleArrayCache$Reference.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class DoubleArrayCache$Reference {

    // ========== ПОЛЯ ==========
    final double[] initial;
    private final boolean clean;
    private final com.sun.marlin.DoubleArrayCache cache;

    // ========== МЕТОДЫ ==========

    DoubleArrayCache$Reference(com.sun.marlin.DoubleArrayCache arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.DoubleArrayCache.createArray
        // Доступ к полям: com.sun.marlin.DoubleArrayCache$Reference.cache, com.sun.marlin.DoubleArrayCache.clean, com.sun.marlin.DoubleArrayCache$Reference.clean, com.sun.marlin.DoubleArrayCache$Reference.initial, com.sun.marlin.MarlinConst.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double[] getArray(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.marlin.DoubleArrayCache.getCacheBucket, com.sun.marlin.DoubleArrayCache$Bucket.getArray, com.sun.marlin.DoubleArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.DoubleArrayCache.createArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.DoubleArrayCache$Reference.cache, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.DoubleArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.oversize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double[] widenArray(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getNewSize, com.sun.marlin.DoubleArrayCache$Reference.getArray, java.lang.System.arraycopy, com.sun.marlin.DoubleArrayCache$Reference.putArray, com.sun.marlin.DoubleArrayCache.getLogPrefix и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.DoubleArrayCache$Reference.cache, com.sun.marlin.DoubleArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double[] putArray(double[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.DoubleArrayCache$Reference.putArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double[] putArray(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.marlin.DoubleArrayCache.fill, com.sun.marlin.DoubleArrayCache.getCacheBucket, com.sun.marlin.DoubleArrayCache$Bucket.putArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.DoubleArrayCache$Reference.clean, com.sun.marlin.DoubleArrayCache$Reference.initial, com.sun.marlin.DoubleArrayCache$Reference.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
