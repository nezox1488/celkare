package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/ByteArrayCache$Reference.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class ByteArrayCache$Reference {

    // ========== ПОЛЯ ==========
    final byte[] initial;
    private final boolean clean;
    private final com.sun.marlin.ByteArrayCache cache;

    // ========== МЕТОДЫ ==========

    ByteArrayCache$Reference(com.sun.marlin.ByteArrayCache arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.ByteArrayCache.createArray
        // Доступ к полям: com.sun.marlin.ByteArrayCache$Reference.cache, com.sun.marlin.ByteArrayCache.clean, com.sun.marlin.ByteArrayCache$Reference.clean, com.sun.marlin.ByteArrayCache$Reference.initial, com.sun.marlin.MarlinConst.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getArray(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.marlin.ByteArrayCache.getCacheBucket, com.sun.marlin.ByteArrayCache$Bucket.getArray, com.sun.marlin.ByteArrayCache.getLogPrefix, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.ByteArrayCache.createArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.ByteArrayCache$Reference.cache, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.ByteArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.oversize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] widenArray(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getNewSize, com.sun.marlin.ByteArrayCache$Reference.getArray, java.lang.System.arraycopy, com.sun.marlin.ByteArrayCache$Reference.putArray, com.sun.marlin.ByteArrayCache.getLogPrefix и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.DO_CHECKS, com.sun.marlin.MarlinConst.DO_STATS, com.sun.marlin.ByteArrayCache$Reference.cache, com.sun.marlin.ByteArrayCache.stats, com.sun.marlin.ArrayCacheConst$CacheStats.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] putArray(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.marlin.ByteArrayCache$Reference.putArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] putArray(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.marlin.ByteArrayCache.fill, com.sun.marlin.ByteArrayCache.getCacheBucket, com.sun.marlin.ByteArrayCache$Bucket.putArray
        // Доступ к полям: com.sun.marlin.ArrayCacheConst.MAX_ARRAY_SIZE, com.sun.marlin.ByteArrayCache$Reference.clean, com.sun.marlin.ByteArrayCache$Reference.initial, com.sun.marlin.ByteArrayCache$Reference.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
