package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheBuilderSpec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CacheBuilderSpec {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Splitter KEYS_SPLITTER;
    private static final com.google.common.base.Splitter KEY_VALUE_SPLITTER;
    private static final com.google.common.collect.ImmutableMap VALUE_PARSERS;
    java.lang.Integer initialCapacity;
    java.lang.Long maximumSize;
    java.lang.Long maximumWeight;
    java.lang.Integer concurrencyLevel;
    com.google.common.cache.LocalCache$Strength keyStrength;
    com.google.common.cache.LocalCache$Strength valueStrength;
    java.lang.Boolean recordStats;
    long writeExpirationDuration;
    java.util.concurrent.TimeUnit writeExpirationTimeUnit;
    long accessExpirationDuration;
    java.util.concurrent.TimeUnit accessExpirationTimeUnit;
    long refreshDuration;
    java.util.concurrent.TimeUnit refreshTimeUnit;
    private final java.lang.String specification;

    // ========== МЕТОДЫ ==========

    private CacheBuilderSpec(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.cache.CacheBuilderSpec parse(java.lang.String arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "blank key-value pair", "key-value pair %s with more th...", "unknown key %s"
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.<init>, java.lang.String.isEmpty, com.google.common.base.Splitter.split, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.KEYS_SPLITTER, com.google.common.cache.CacheBuilderSpec.KEY_VALUE_SPLITTER, com.google.common.cache.CacheBuilderSpec.VALUE_PARSERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.CacheBuilderSpec disableCaching() {
        // Байткод инструкций: 3
        // Строковые константы: "maximumSize=0"
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.CacheBuilder toCacheBuilder() {
        // Байткод инструкций: 133
        // Вызовы методов: com.google.common.cache.CacheBuilder.newBuilder, java.lang.Integer.intValue, com.google.common.cache.CacheBuilder.initialCapacity, java.lang.Long.longValue, com.google.common.cache.CacheBuilder.maximumSize и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.initialCapacity, com.google.common.cache.CacheBuilderSpec.maximumSize, com.google.common.cache.CacheBuilderSpec.maximumWeight, com.google.common.cache.CacheBuilderSpec.concurrencyLevel, com.google.common.cache.CacheBuilderSpec.keyStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toParsableString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.cache.CacheBuilderSpec.toParsableString, com.google.common.base.MoreObjects$ToStringHelper.addValue, com.google.common.base.MoreObjects$ToStringHelper.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 63
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.durationInNanos, com.google.common.base.Objects.hashCode и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.initialCapacity, com.google.common.cache.CacheBuilderSpec.maximumSize, com.google.common.cache.CacheBuilderSpec.maximumWeight, com.google.common.cache.CacheBuilderSpec.concurrencyLevel, com.google.common.cache.CacheBuilderSpec.keyStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: com.google.common.base.Objects.equal, com.google.common.cache.CacheBuilderSpec.durationInNanos и другие...
        // Доступ к полям: com.google.common.cache.CacheBuilderSpec.initialCapacity, com.google.common.cache.CacheBuilderSpec.maximumSize, com.google.common.cache.CacheBuilderSpec.maximumWeight, com.google.common.cache.CacheBuilderSpec.concurrencyLevel, com.google.common.cache.CacheBuilderSpec.keyStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Long durationInNanos(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String format(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.CacheBuilderSpec.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
