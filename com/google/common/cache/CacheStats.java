package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheStats.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CacheStats {

    // ========== ПОЛЯ ==========
    private final long hitCount;
    private final long missCount;
    private final long loadSuccessCount;
    private final long loadExceptionCount;
    private final long totalLoadTime;
    private final long evictionCount;

    // ========== МЕТОДЫ ==========

    public CacheStats(long arg0, long arg1, long arg2, long arg3, long arg4, long arg5) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkArgument и другие...
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long requestCount() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long hitCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double hitRate() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.CacheStats.requestCount
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long missCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.missCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double missRate() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.CacheStats.requestCount
        // Доступ к полям: com.google.common.cache.CacheStats.missCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long loadCount() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long loadSuccessCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.loadSuccessCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long loadExceptionCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.loadExceptionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double loadExceptionRate() {
        // Байткод инструкций: 21
        // Доступ к полям: com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long totalLoadTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double averageLoadPenalty() {
        // Байткод инструкций: 21
        // Доступ к полям: com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long evictionCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheStats.evictionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.cache.CacheStats minus(com.google.common.cache.CacheStats arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Math.max, com.google.common.cache.CacheStats.<init>
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheStats plus(com.google.common.cache.CacheStats arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.cache.CacheStats.<init>
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Long.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Строковые константы: "hitCount", "missCount", "loadSuccessCount" и еще 3
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.cache.CacheStats.hitCount, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount, com.google.common.cache.CacheStats.loadExceptionCount, com.google.common.cache.CacheStats.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
