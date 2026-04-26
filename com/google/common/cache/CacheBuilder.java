package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CacheBuilder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_EXPIRATION_NANOS = 0;
    private static final int DEFAULT_REFRESH_NANOS = 0;
    static final com.google.common.base.Supplier NULL_STATS_COUNTER;
    static final com.google.common.cache.CacheStats EMPTY_STATS;
    static final com.google.common.base.Supplier CACHE_STATS_COUNTER;
    static final com.google.common.base.Ticker NULL_TICKER;
    private static final java.util.logging.Logger logger;
    static final int UNSET_INT = -1;
    boolean strictParsing;
    int initialCapacity;
    int concurrencyLevel;
    long maximumSize;
    long maximumWeight;
    com.google.common.cache.Weigher weigher;
    com.google.common.cache.LocalCache$Strength keyStrength;
    com.google.common.cache.LocalCache$Strength valueStrength;
    long expireAfterWriteNanos;
    long expireAfterAccessNanos;
    long refreshNanos;
    com.google.common.base.Equivalence keyEquivalence;
    com.google.common.base.Equivalence valueEquivalence;
    com.google.common.cache.RemovalListener removalListener;
    com.google.common.base.Ticker ticker;
    com.google.common.base.Supplier statsCounterSupplier;

    // ========== МЕТОДЫ ==========

    CacheBuilder() {
        // Байткод инструкций: 30
        // Числовые константы: -1, -1, -1, -1, -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.cache.CacheBuilder.strictParsing, com.google.common.cache.CacheBuilder.initialCapacity, com.google.common.cache.CacheBuilder.concurrencyLevel, com.google.common.cache.CacheBuilder.maximumSize, com.google.common.cache.CacheBuilder.maximumWeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.cache.CacheBuilder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheBuilder from(com.google.common.cache.CacheBuilderSpec arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.toCacheBuilder, com.google.common.cache.CacheBuilder.lenientParsing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheBuilder from(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.parse, com.google.common.cache.CacheBuilder.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder lenientParsing() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.cache.CacheBuilder.strictParsing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder keyEquivalence(com.google.common.base.Equivalence arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "key equivalence was already se..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Equivalence getKeyEquivalence() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.CacheBuilder.getKeyStrength, com.google.common.cache.LocalCache$Strength.defaultEquivalence, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder valueEquivalence(com.google.common.base.Equivalence arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "value equivalence was already ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Equivalence getValueEquivalence() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.CacheBuilder.getValueStrength, com.google.common.cache.LocalCache$Strength.defaultEquivalence, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder initialCapacity(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "initial capacity was already s..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.cache.CacheBuilder.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getInitialCapacity() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.CacheBuilder.initialCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.cache.CacheBuilder concurrencyLevel(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "concurrency level was already ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.cache.CacheBuilder.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getConcurrencyLevel() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.CacheBuilder.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.cache.CacheBuilder maximumSize(long arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "maximum size was already set t...", "maximum weight was already set...", "maximum size can not be combin..." и еще 1
        // Числовые константы: -1, -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilder.maximumSize, com.google.common.cache.CacheBuilder.maximumWeight, com.google.common.cache.CacheBuilder.weigher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder maximumWeight(long arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "maximum weight was already set...", "maximum size was already set t...", "maximum weight must not be neg..."
        // Числовые константы: -1, -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.cache.CacheBuilder.maximumWeight, com.google.common.cache.CacheBuilder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder weigher(com.google.common.cache.Weigher arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "weigher can not be combined wi..."
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.weigher, com.google.common.cache.CacheBuilder.strictParsing, com.google.common.cache.CacheBuilder.maximumSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getMaximumWeight() {
        // Байткод инструкций: 25
        // Доступ к полям: com.google.common.cache.CacheBuilder.expireAfterWriteNanos, com.google.common.cache.CacheBuilder.expireAfterAccessNanos, com.google.common.cache.CacheBuilder.weigher, com.google.common.cache.CacheBuilder.maximumSize, com.google.common.cache.CacheBuilder.maximumWeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    com.google.common.cache.Weigher getWeigher() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.weigher, com.google.common.cache.CacheBuilder$OneWeigher.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder weakKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilder.setKeyStrength
        // Доступ к полям: com.google.common.cache.LocalCache$Strength.WEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder setKeyStrength(com.google.common.cache.LocalCache$Strength arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Key strength was already set t..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.keyStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$Strength getKeyStrength() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.keyStrength, com.google.common.cache.LocalCache$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder weakValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilder.setValueStrength
        // Доступ к полям: com.google.common.cache.LocalCache$Strength.WEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder softValues() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilder.setValueStrength
        // Доступ к полям: com.google.common.cache.LocalCache$Strength.SOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder setValueStrength(com.google.common.cache.LocalCache$Strength arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Value strength was already set..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.valueStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$Strength getValueStrength() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.valueStrength, com.google.common.cache.LocalCache$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder expireAfterWrite(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "expireAfterWrite was already s...", "duration cannot be negative: %..."
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument, java.util.concurrent.TimeUnit.toNanos
        // Доступ к полям: com.google.common.cache.CacheBuilder.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getExpireAfterWriteNanos() {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: com.google.common.cache.CacheBuilder.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.cache.CacheBuilder expireAfterAccess(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "expireAfterAccess was already ...", "duration cannot be negative: %..."
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument, java.util.concurrent.TimeUnit.toNanos
        // Доступ к полям: com.google.common.cache.CacheBuilder.expireAfterAccessNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getExpireAfterAccessNanos() {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: com.google.common.cache.CacheBuilder.expireAfterAccessNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.cache.CacheBuilder refreshAfterWrite(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "refresh was already set to %s ...", "duration must be positive: %s ..."
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkArgument, java.util.concurrent.TimeUnit.toNanos
        // Доступ к полям: com.google.common.cache.CacheBuilder.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getRefreshNanos() {
        // Байткод инструкций: 12
        // Числовые константы: -1
        // Доступ к полям: com.google.common.cache.CacheBuilder.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.cache.CacheBuilder ticker(com.google.common.base.Ticker arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.ticker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Ticker getTicker(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Ticker.systemTicker
        // Доступ к полям: com.google.common.cache.CacheBuilder.ticker, com.google.common.cache.CacheBuilder.NULL_TICKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder removalListener(com.google.common.cache.RemovalListener arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkState, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.removalListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.RemovalListener getRemovalListener() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.cache.CacheBuilder.removalListener, com.google.common.cache.CacheBuilder$NullListener.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.CacheBuilder recordStats() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.cache.CacheBuilder.CACHE_STATS_COUNTER, com.google.common.cache.CacheBuilder.statsCounterSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isRecordingStats() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.cache.CacheBuilder.statsCounterSupplier, com.google.common.cache.CacheBuilder.CACHE_STATS_COUNTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.base.Supplier getStatsCounterSupplier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheBuilder.statsCounterSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LoadingCache build(com.google.common.cache.CacheLoader arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.CacheBuilder.checkWeightWithWeigher, com.google.common.cache.LocalCache$LocalLoadingCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.Cache build() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.cache.CacheBuilder.checkWeightWithWeigher, com.google.common.cache.CacheBuilder.checkNonLoadingCache, com.google.common.cache.LocalCache$LocalManualCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkNonLoadingCache() {
        // Байткод инструкций: 13
        // Строковые константы: "refreshAfterWrite requires a L..."
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.cache.CacheBuilder.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkWeightWithWeigher() {
        // Байткод инструкций: 45
        // Строковые константы: "maximumWeight requires weigher", "weigher requires maximumWeight", "ignoring weigher specified wit..."
        // Числовые константы: -1, -1, -1
        // Вызовы методов: com.google.common.base.Preconditions.checkState, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.cache.CacheBuilder.weigher, com.google.common.cache.CacheBuilder.maximumWeight, com.google.common.cache.CacheBuilder.strictParsing, com.google.common.cache.CacheBuilder.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 138
        // Строковые константы: "initialCapacity", "concurrencyLevel", "maximumSize" и еще 10
        // Числовые константы: -1, -1, -1, -1
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilder.initialCapacity, com.google.common.cache.CacheBuilder.concurrencyLevel, com.google.common.cache.CacheBuilder.maximumSize, com.google.common.cache.CacheBuilder.maximumWeight, com.google.common.cache.CacheBuilder.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
