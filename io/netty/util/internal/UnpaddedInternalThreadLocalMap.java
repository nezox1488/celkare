package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/UnpaddedInternalThreadLocalMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class UnpaddedInternalThreadLocalMap {

    // ========== ПОЛЯ ==========
    static final java.lang.ThreadLocal slowThreadLocalMap;
    static final java.util.concurrent.atomic.AtomicInteger nextIndex;
    java.lang.Object[] indexedVariables;
    int futureListenerStackDepth;
    int localChannelReaderStackDepth;
    java.util.Map handlerSharableCache;
    io.netty.util.internal.IntegerHolder counterHashCode;
    io.netty.util.internal.ThreadLocalRandom random;
    java.util.Map typeParameterMatcherGetCache;
    java.util.Map typeParameterMatcherFindCache;
    java.lang.StringBuilder stringBuilder;
    java.util.Map charsetEncoderCache;
    java.util.Map charsetDecoderCache;
    java.util.ArrayList arrayList;

    // ========== МЕТОДЫ ==========

    UnpaddedInternalThreadLocalMap(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.internal.UnpaddedInternalThreadLocalMap.indexedVariables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
