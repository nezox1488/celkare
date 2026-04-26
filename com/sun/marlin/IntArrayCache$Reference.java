package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/IntArrayCache$Reference.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class IntArrayCache$Reference {

    // ========== ПОЛЯ ==========
    final int[] initial;
    private final boolean clean;
    private final com.sun.marlin.IntArrayCache cache;

    // ========== МЕТОДЫ ==========

    IntArrayCache$Reference(com.sun.marlin.IntArrayCache arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.IntArrayCache.createArray
        // Доступ к полям: com.sun.marlin.IntArrayCache$Reference.cache, com.sun.marlin.IntArrayCache.clean, com.sun.marlin.IntArrayCache$Reference.clean, com.sun.marlin.IntArrayCache$Reference.initial, com.sun.marlin.MarlinConst.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int[] getArray(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.marlin.IntArrayCache.getCacheBucket, com.sun.marlin.IntArrayCache$Bucket.getArray, com.sun.marlin.IntArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.IntArrayCache.createArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.IntArrayCache$Reference.cache, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.IntArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.oversize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] widenArray(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getNewSize, com.sun.marlin.IntArrayCache$Reference.getArray, java.lang.System.arraycopy, com.sun.marlin.IntArrayCache$Reference.putArray, com.sun.marlin.IntArrayCache.getLogPrefix и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.IntArrayCache$Reference.cache, com.sun.marlin.IntArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] putArray(int[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.IntArrayCache$Reference.putArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] putArray(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.marlin.IntArrayCache.fill, com.sun.marlin.IntArrayCache.getCacheBucket, com.sun.marlin.IntArrayCache$Bucket.putArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.IntArrayCache$Reference.clean, com.sun.marlin.IntArrayCache$Reference.initial, com.sun.marlin.IntArrayCache$Reference.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
