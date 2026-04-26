package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/FastThreadLocal.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastThreadLocal {

    // ========== ПОЛЯ ==========
    private static final int variablesToRemoveIndex;
    private final int index;

    // ========== МЕТОДЫ ==========

    public static void removeAll() {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.getIfSet, io.netty.util.internal.InternalThreadLocalMap.indexedVariable, java.util.Set.size, java.util.Set.toArray, io.netty.util.concurrent.FastThreadLocal.remove и другие...
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.variablesToRemoveIndex, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int size() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.getIfSet, io.netty.util.internal.InternalThreadLocalMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void destroy() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addToVariablesToRemove(io.netty.util.internal.InternalThreadLocalMap arg0, io.netty.util.concurrent.FastThreadLocal arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.indexedVariable, java.util.IdentityHashMap.<init>, java.util.Collections.newSetFromMap, io.netty.util.internal.InternalThreadLocalMap.setIndexedVariable, java.util.Set.add
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.variablesToRemoveIndex, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void removeFromVariablesToRemove(io.netty.util.internal.InternalThreadLocalMap arg0, io.netty.util.concurrent.FastThreadLocal arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.indexedVariable, java.util.Set.remove
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.variablesToRemoveIndex, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocal() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.InternalThreadLocalMap.nextVariableIndex
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object get() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.indexedVariable, io.netty.util.concurrent.FastThreadLocal.initialize, io.netty.util.concurrent.FastThreadLocal.registerCleaner
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void registerCleaner(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.util.concurrent.FastThreadLocalThread.willCleanupFastThreadLocals, io.netty.util.internal.InternalThreadLocalMap.isCleanerFlagSet, io.netty.util.internal.InternalThreadLocalMap.setCleanerFlag, io.netty.util.concurrent.FastThreadLocal$1.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object get(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.indexedVariable, io.netty.util.concurrent.FastThreadLocal.initialize
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object initialize(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.initialValue, io.netty.util.internal.PlatformDependent.throwException, io.netty.util.internal.InternalThreadLocalMap.setIndexedVariable, io.netty.util.concurrent.FastThreadLocal.addToVariablesToRemove
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void set(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.concurrent.FastThreadLocal.setKnownNotUnset, io.netty.util.concurrent.FastThreadLocal.registerCleaner, io.netty.util.concurrent.FastThreadLocal.remove
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(io.netty.util.internal.InternalThreadLocalMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.setKnownNotUnset, io.netty.util.concurrent.FastThreadLocal.remove
        // Доступ к полям: io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean setKnownNotUnset(io.netty.util.internal.InternalThreadLocalMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.setIndexedVariable, io.netty.util.concurrent.FastThreadLocal.addToVariablesToRemove
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSet() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.getIfSet, io.netty.util.concurrent.FastThreadLocal.isSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSet(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.isIndexedVariableSet
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.getIfSet, io.netty.util.concurrent.FastThreadLocal.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void remove(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.removeIndexedVariable, io.netty.util.concurrent.FastThreadLocal.removeFromVariablesToRemove, io.netty.util.concurrent.FastThreadLocal.onRemoval, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocal.index, io.netty.util.internal.InternalThreadLocalMap.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object initialValue() throws java.lang.Exception {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onRemoval(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
