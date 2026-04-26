package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/InternalThreadLocalMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class InternalThreadLocalMap extends io.netty.util.internal.UnpaddedInternalThreadLocalMap {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int DEFAULT_ARRAY_LIST_INITIAL_CAPACITY = 8;
    private static final int STRING_BUILDER_INITIAL_SIZE;
    private static final int STRING_BUILDER_MAX_SIZE;
    public static final java.lang.Object UNSET;
    private java.util.BitSet cleanerFlags;
    public long rp1;
    public long rp2;
    public long rp3;
    public long rp4;
    public long rp5;
    public long rp6;
    public long rp7;
    public long rp8;
    public long rp9;

    // ========== МЕТОДЫ ==========

    public static io.netty.util.internal.InternalThreadLocalMap getIfSet() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.concurrent.FastThreadLocalThread.threadLocalMap, java.lang.ThreadLocal.get
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.slowThreadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.InternalThreadLocalMap get() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.internal.InternalThreadLocalMap.fastGet, io.netty.util.internal.InternalThreadLocalMap.slowGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.util.internal.InternalThreadLocalMap fastGet(io.netty.util.concurrent.FastThreadLocalThread arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalThread.threadLocalMap, io.netty.util.internal.InternalThreadLocalMap.<init>, io.netty.util.concurrent.FastThreadLocalThread.setThreadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.util.internal.InternalThreadLocalMap slowGet() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ThreadLocal.get, io.netty.util.internal.InternalThreadLocalMap.<init>, java.lang.ThreadLocal.set
        // Доступ к полям: io.netty.util.internal.UnpaddedInternalThreadLocalMap.slowThreadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void remove() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.concurrent.FastThreadLocalThread.setThreadLocalMap, java.lang.ThreadLocal.remove
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.slowThreadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void destroy() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.ThreadLocal.remove
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.slowThreadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int nextVariableIndex() {
        // Байткод инструкций: 16
        // Строковые константы: "too many thread-local indexed ..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.util.concurrent.atomic.AtomicInteger.decrementAndGet, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastVariableIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private InternalThreadLocalMap() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.newIndexedVariableTable, io.netty.util.internal.UnpaddedInternalThreadLocalMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object[] newIndexedVariableTable() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 85
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.futureListenerStackDepth, io.netty.util.internal.InternalThreadLocalMap.localChannelReaderStackDepth, io.netty.util.internal.InternalThreadLocalMap.handlerSharableCache, io.netty.util.internal.InternalThreadLocalMap.counterHashCode, io.netty.util.internal.InternalThreadLocalMap.random
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.StringBuilder stringBuilder() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.capacity, java.lang.StringBuilder.setLength, java.lang.StringBuilder.trimToSize
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.stringBuilder, io.netty.util.internal.InternalThreadLocalMap.STRING_BUILDER_INITIAL_SIZE, io.netty.util.internal.InternalThreadLocalMap.STRING_BUILDER_MAX_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map charsetEncoderCache() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.IdentityHashMap.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.charsetEncoderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map charsetDecoderCache() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.IdentityHashMap.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.charsetDecoderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ArrayList arrayList() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.arrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ArrayList arrayList(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ArrayList.clear, java.util.ArrayList.ensureCapacity
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.arrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int futureListenerStackDepth() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.futureListenerStackDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFutureListenerStackDepth(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.futureListenerStackDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.internal.ThreadLocalRandom random() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.ThreadLocalRandom.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.random
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map typeParameterMatcherGetCache() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.IdentityHashMap.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.typeParameterMatcherGetCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map typeParameterMatcherFindCache() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.IdentityHashMap.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.typeParameterMatcherFindCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.internal.IntegerHolder counterHashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.counterHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCounterHashCode(io.netty.util.internal.IntegerHolder arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.counterHashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map handlerSharableCache() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.WeakHashMap.<init>
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.handlerSharableCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int localChannelReaderStackDepth() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.localChannelReaderStackDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLocalChannelReaderStackDepth(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.localChannelReaderStackDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object indexedVariable(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.indexedVariables, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setIndexedVariable(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.expandIndexedVariableTableAndSet
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.indexedVariables, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void expandIndexedVariableTableAndSet(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Arrays.copyOf, java.util.Arrays.fill и другие...
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.indexedVariables, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object removeIndexedVariable(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.indexedVariables, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIndexedVariableSet(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.indexedVariables, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCleanerFlagSet(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.BitSet.get
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.cleanerFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCleanerFlag(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.BitSet.<init>, java.util.BitSet.set
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.cleanerFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
