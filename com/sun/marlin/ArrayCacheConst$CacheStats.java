package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/ArrayCacheConst$CacheStats.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class ArrayCacheConst$CacheStats {

    // ========== ПОЛЯ ==========
    final java.lang.String name;
    final com.sun.marlin.ArrayCacheConst$BucketStats[] bucketStats;
    int resize;
    int oversize;
    long totalInitial;

    // ========== МЕТОДЫ ==========

    ArrayCacheConst$CacheStats(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.ArrayCacheConst$BucketStats.<init>
        // Доступ к полям: com.sun.marlin.ArrayCacheConst$CacheStats.resize, com.sun.marlin.ArrayCacheConst$CacheStats.oversize, com.sun.marlin.ArrayCacheConst$CacheStats.totalInitial, com.sun.marlin.ArrayCacheConst$CacheStats.name, com.sun.marlin.ArrayCacheConst$CacheStats.bucketStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.marlin.ArrayCacheConst$BucketStats.reset
        // Доступ к полям: com.sun.marlin.ArrayCacheConst$CacheStats.resize, com.sun.marlin.ArrayCacheConst$CacheStats.oversize, com.sun.marlin.ArrayCacheConst$CacheStats.bucketStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long dumpStats() {
        // Байткод инструкций: 106
        // Вызовы методов: com.sun.marlin.ArrayCacheConst$CacheStats.getByteFactor, com.sun.marlin.ArrayCacheConst$CacheStats.getTotalInitialBytes, com.sun.marlin.MarlinUtils.logInfo и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.ArrayCacheConst$CacheStats.bucketStats, com.sun.marlin.ArrayCacheConst$BucketStats.maxSize, com.sun.marlin.ArrayCacheConst.ARRAY_SIZES, com.sun.marlin.ArrayCacheConst$CacheStats.totalInitial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int getByteFactor() {
        // Байткод инструкций: 27
        // Строковые константы: "Int", "Float", "Double"
        // Вызовы методов: java.lang.String.contains
        // Доступ к полям: com.sun.marlin.ArrayCacheConst$CacheStats.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getTotalInitialBytes() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.ArrayCacheConst$CacheStats.getByteFactor
        // Доступ к полям: com.sun.marlin.ArrayCacheConst$CacheStats.totalInitial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
