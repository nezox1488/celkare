package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/AbstractCache$SimpleStatsCounter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class AbstractCache$SimpleStatsCounter implements com.google.common.cache.AbstractCache$StatsCounter {

    // ========== ПОЛЯ ==========
    private final com.google.common.cache.LongAddable hitCount;
    private final com.google.common.cache.LongAddable missCount;
    private final com.google.common.cache.LongAddable loadSuccessCount;
    private final com.google.common.cache.LongAddable loadExceptionCount;
    private final com.google.common.cache.LongAddable totalLoadTime;
    private final com.google.common.cache.LongAddable evictionCount;

    // ========== МЕТОДЫ ==========

    public AbstractCache$SimpleStatsCounter() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.google.common.cache.LongAddables.create
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.hitCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.missCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadSuccessCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadExceptionCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordHits(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LongAddable.add
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.hitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordMisses(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LongAddable.add
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.missCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordLoadSuccess(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LongAddable.increment, com.google.common.cache.LongAddable.add
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.loadSuccessCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordLoadException(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LongAddable.increment, com.google.common.cache.LongAddable.add
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.loadExceptionCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void recordEviction() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAddable.increment
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.evictionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.CacheStats snapshot() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.cache.LongAddable.sum, com.google.common.cache.CacheStats.<init>
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.hitCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.missCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadSuccessCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadExceptionCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void incrementBy(com.google.common.cache.AbstractCache$StatsCounter arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.cache.AbstractCache$StatsCounter.snapshot, com.google.common.cache.CacheStats.hitCount, com.google.common.cache.LongAddable.add, com.google.common.cache.CacheStats.missCount, com.google.common.cache.CacheStats.loadSuccessCount
        // Доступ к полям: com.google.common.cache.AbstractCache$SimpleStatsCounter.hitCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.missCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadSuccessCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.loadExceptionCount, com.google.common.cache.AbstractCache$SimpleStatsCounter.totalLoadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
