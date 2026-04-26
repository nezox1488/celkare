package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/ByteArrayCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ByteArrayCache implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    final boolean clean;
    private final int bucketCapacity;
    private java.lang.ref.WeakReference refBuckets;
    final com.sun.marlin.ArrayCacheConst$CacheStats stats;

    // ========== МЕТОДЫ ==========

    ByteArrayCache(boolean arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.ByteArrayCache.getLogPrefix, com.sun.marlin.ArrayCacheConst$CacheStats.<init>
        // Доступ к полям: com.sun.marlin.ByteArrayCache.refBuckets, com.sun.marlin.ByteArrayCache.clean, com.sun.marlin.ByteArrayCache.bucketCapacity, com.sun.marlin.ByteArrayCache.DO_STATS, com.sun.marlin.ByteArrayCache.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.marlin.ByteArrayCache$Bucket getCacheBucket(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.ArrayCacheConst.getBucket, com.sun.marlin.ByteArrayCache.getBuckets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.marlin.ByteArrayCache$Bucket[] getBuckets() {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.marlin.ByteArrayCache$Bucket.<init>, java.lang.ref.WeakReference.<init> и другие...
        // Доступ к полям: com.sun.marlin.ByteArrayCache.refBuckets, com.sun.marlin.ByteArrayCache.clean, com.sun.marlin.ArrayCacheConst.ARRAY_SIZES, com.sun.marlin.ByteArrayCache.bucketCapacity, com.sun.marlin.ByteArrayCache.DO_STATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.marlin.ByteArrayCache$Reference createRef(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.ByteArrayCache$Reference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] createArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void fill(byte[] arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.fill, com.sun.marlin.ByteArrayCache.check
        // Доступ к полям: com.sun.marlin.ByteArrayCache.DO_CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void check(byte[] arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Arrays.toString, java.lang.Throwable.<init>, com.sun.marlin.MarlinUtils.logException, java.util.Arrays.fill
        // Доступ к полям: com.sun.marlin.ByteArrayCache.DO_CHECKS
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
