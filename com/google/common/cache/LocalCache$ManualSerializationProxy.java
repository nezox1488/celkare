package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$ManualSerializationProxy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$ManualSerializationProxy extends com.google.common.cache.ForwardingCache implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    final com.google.common.cache.LocalCache$Strength keyStrength;
    final com.google.common.cache.LocalCache$Strength valueStrength;
    final com.google.common.base.Equivalence keyEquivalence;
    final com.google.common.base.Equivalence valueEquivalence;
    final long expireAfterWriteNanos;
    final long expireAfterAccessNanos;
    final long maxWeight;
    final com.google.common.cache.Weigher weigher;
    final int concurrencyLevel;
    final com.google.common.cache.RemovalListener removalListener;
    final com.google.common.base.Ticker ticker;
    final com.google.common.cache.CacheLoader loader;
    transient com.google.common.cache.Cache delegate;

    // ========== МЕТОДЫ ==========

    LocalCache$ManualSerializationProxy(com.google.common.cache.LocalCache arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.cache.LocalCache$ManualSerializationProxy.<init>
        // Доступ к полям: com.google.common.cache.LocalCache.keyStrength, com.google.common.cache.LocalCache.valueStrength, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache.valueEquivalence, com.google.common.cache.LocalCache.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LocalCache$ManualSerializationProxy(com.google.common.cache.LocalCache$Strength arg0, com.google.common.cache.LocalCache$Strength arg1, com.google.common.base.Equivalence arg2, com.google.common.base.Equivalence arg3, long arg4, long arg5, long arg6, com.google.common.cache.Weigher arg7, int arg8, com.google.common.cache.RemovalListener arg9, com.google.common.base.Ticker arg10, com.google.common.cache.CacheLoader arg11) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.cache.ForwardingCache.<init>, com.google.common.base.Ticker.systemTicker
        // Доступ к полям: com.google.common.cache.LocalCache$ManualSerializationProxy.keyStrength, com.google.common.cache.LocalCache$ManualSerializationProxy.valueStrength, com.google.common.cache.LocalCache$ManualSerializationProxy.keyEquivalence, com.google.common.cache.LocalCache$ManualSerializationProxy.valueEquivalence, com.google.common.cache.LocalCache$ManualSerializationProxy.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.cache.CacheBuilder recreateCacheBuilder() {
        // Байткод инструкций: 90
        // Числовые константы: -1, -1
        // Вызовы методов: com.google.common.cache.CacheBuilder.newBuilder, com.google.common.cache.CacheBuilder.setKeyStrength, com.google.common.cache.CacheBuilder.setValueStrength, com.google.common.cache.CacheBuilder.keyEquivalence, com.google.common.cache.CacheBuilder.valueEquivalence и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$ManualSerializationProxy.keyStrength, com.google.common.cache.LocalCache$ManualSerializationProxy.valueStrength, com.google.common.cache.LocalCache$ManualSerializationProxy.keyEquivalence, com.google.common.cache.LocalCache$ManualSerializationProxy.valueEquivalence, com.google.common.cache.LocalCache$ManualSerializationProxy.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.cache.LocalCache$ManualSerializationProxy.recreateCacheBuilder, com.google.common.cache.CacheBuilder.build
        // Доступ к полям: com.google.common.cache.LocalCache$ManualSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$ManualSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.google.common.cache.Cache delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$ManualSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$ManualSerializationProxy.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
