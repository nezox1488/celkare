package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/FloatArrayCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class FloatArrayCache implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    final boolean clean;
    private final int bucketCapacity;
    private java.lang.ref.WeakReference refBuckets;
    final com.sun.marlin.ArrayCacheConst$CacheStats stats;

    // ========== МЕТОДЫ ==========

    FloatArrayCache(boolean arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.FloatArrayCache.getLogPrefix, com.sun.marlin.ArrayCacheConst$CacheStats.<init>
        // Доступ к полям: com.sun.marlin.FloatArrayCache.refBuckets, com.sun.marlin.FloatArrayCache.clean, com.sun.marlin.FloatArrayCache.bucketCapacity, com.sun.marlin.FloatArrayCache.DO_STATS, com.sun.marlin.FloatArrayCache.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.marlin.FloatArrayCache$Bucket getCacheBucket(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getBucket, com.sun.marlin.FloatArrayCache.getBuckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.marlin.FloatArrayCache$Bucket[] getBuckets() {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.marlin.FloatArrayCache$Bucket.<init>, java.lang.ref.WeakReference.<init> и другие...
        // Доступ к полям: com.sun.marlin.FloatArrayCache.refBuckets, com.sun.marlin.FloatArrayCache.clean, com.sun.marlin.ArrayCacheConst.ARRAY_SIZES, com.sun.marlin.FloatArrayCache.bucketCapacity, com.sun.marlin.FloatArrayCache.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.FloatArrayCache$Reference createRef(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.FloatArrayCache$Reference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float[] createArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void fill(float[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.fill, com.sun.marlin.FloatArrayCache.check
        // Доступ к полям: com.sun.marlin.FloatArrayCache.DO_CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(float[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Arrays.toString, java.lang.Throwable.<init>, com.sun.marlin.MarlinUtils.logException, java.util.Arrays.fill
        // Доступ к полям: com.sun.marlin.FloatArrayCache.DO_CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getLogPrefix(boolean arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Clean", "Dirty"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
