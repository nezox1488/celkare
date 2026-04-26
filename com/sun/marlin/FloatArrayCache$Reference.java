package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/FloatArrayCache$Reference.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class FloatArrayCache$Reference {

    // ========== ПОЛЯ ==========
    final float[] initial;
    private final boolean clean;
    private final com.sun.marlin.FloatArrayCache cache;

    // ========== МЕТОДЫ ==========

    FloatArrayCache$Reference(com.sun.marlin.FloatArrayCache arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.FloatArrayCache.createArray
        // Доступ к полям: com.sun.marlin.FloatArrayCache$Reference.cache, com.sun.marlin.FloatArrayCache.clean, com.sun.marlin.FloatArrayCache$Reference.clean, com.sun.marlin.FloatArrayCache$Reference.initial, com.sun.marlin.MarlinConst.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    float[] getArray(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.marlin.FloatArrayCache.getCacheBucket, com.sun.marlin.FloatArrayCache$Bucket.getArray, com.sun.marlin.FloatArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.FloatArrayCache.createArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.FloatArrayCache$Reference.cache, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.FloatArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.oversize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] widenArray(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getNewSize, com.sun.marlin.FloatArrayCache$Reference.getArray, java.lang.System.arraycopy, com.sun.marlin.FloatArrayCache$Reference.putArray, com.sun.marlin.FloatArrayCache.getLogPrefix и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.FloatArrayCache$Reference.cache, com.sun.marlin.FloatArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] putArray(float[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.FloatArrayCache$Reference.putArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] putArray(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.marlin.FloatArrayCache.fill, com.sun.marlin.FloatArrayCache.getCacheBucket, com.sun.marlin.FloatArrayCache$Bucket.putArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.FloatArrayCache$Reference.clean, com.sun.marlin.FloatArrayCache$Reference.initial, com.sun.marlin.FloatArrayCache$Reference.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
