package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/DoubleArrayCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DoubleArrayCache implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    final boolean clean;
    private final int bucketCapacity;
    private java.lang.ref.WeakReference refBuckets;
    final com.sun.marlin.ArrayCacheConst$CacheStats stats;

    // ========== МЕТОДЫ ==========

    DoubleArrayCache(boolean arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.DoubleArrayCache.getLogPrefix, com.sun.marlin.ArrayCacheConst$CacheStats.<init>
        // Доступ к полям: com.sun.marlin.DoubleArrayCache.refBuckets, com.sun.marlin.DoubleArrayCache.clean, com.sun.marlin.DoubleArrayCache.bucketCapacity, com.sun.marlin.DoubleArrayCache.DO_STATS, com.sun.marlin.DoubleArrayCache.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.marlin.DoubleArrayCache$Bucket getCacheBucket(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getBucket, com.sun.marlin.DoubleArrayCache.getBuckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.marlin.DoubleArrayCache$Bucket[] getBuckets() {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.marlin.DoubleArrayCache$Bucket.<init>, java.lang.ref.WeakReference.<init> и другие...
        // Доступ к полям: com.sun.marlin.DoubleArrayCache.refBuckets, com.sun.marlin.DoubleArrayCache.clean, com.sun.marlin.ArrayCacheConst.ARRAY_SIZES, com.sun.marlin.DoubleArrayCache.bucketCapacity, com.sun.marlin.DoubleArrayCache.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.DoubleArrayCache$Reference createRef(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.DoubleArrayCache$Reference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double[] createArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void fill(double[] arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.fill, com.sun.marlin.DoubleArrayCache.check
        // Доступ к полям: com.sun.marlin.DoubleArrayCache.DO_CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(double[] arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Arrays.toString, java.lang.Throwable.<init>, com.sun.marlin.MarlinUtils.logException, java.util.Arrays.fill
        // Доступ к полям: com.sun.marlin.DoubleArrayCache.DO_CHECKS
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
