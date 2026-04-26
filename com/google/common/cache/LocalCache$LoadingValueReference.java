package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$LoadingValueReference.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$LoadingValueReference implements com.google.common.cache.LocalCache$ValueReference {

    // ========== ПОЛЯ ==========
    volatile com.google.common.cache.LocalCache$ValueReference oldValue;
    final com.google.common.util.concurrent.SettableFuture futureValue;
    final com.google.common.base.Stopwatch stopwatch;

    // ========== МЕТОДЫ ==========

    public LocalCache$LoadingValueReference() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$LoadingValueReference.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalCache$LoadingValueReference(com.google.common.cache.LocalCache$ValueReference arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.google.common.util.concurrent.SettableFuture.create, com.google.common.base.Stopwatch.createUnstarted, com.google.common.cache.LocalCache.unset
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.futureValue, com.google.common.cache.LocalCache$LoadingValueReference.stopwatch, com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLoading() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.isActive
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getWeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.getWeight
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean set(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.SettableFuture.set
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.futureValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setException(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.SettableFuture.setException
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.futureValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.util.concurrent.ListenableFuture fullyFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.Futures.immediateFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void notifyNewValue(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache$LoadingValueReference.set, com.google.common.cache.LocalCache.unset
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.ListenableFuture loadFuture(java.lang.Object arg0, com.google.common.cache.CacheLoader arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: com.google.common.base.Stopwatch.start, com.google.common.cache.LocalCache$ValueReference.get, com.google.common.cache.CacheLoader.load, com.google.common.cache.LocalCache$LoadingValueReference.set, com.google.common.util.concurrent.Futures.immediateFuture и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.stopwatch, com.google.common.cache.LocalCache$LoadingValueReference.oldValue, com.google.common.cache.LocalCache$LoadingValueReference.futureValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Stopwatch.start, com.google.common.cache.LocalCache$ValueReference.waitForValue, java.util.function.BiFunction.apply, com.google.common.cache.LocalCache$LoadingValueReference.set
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.stopwatch, com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long elapsedNanos() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Stopwatch.elapsed
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.stopwatch, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object waitForValue() throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.futureValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.get
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ValueReference getOldValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.LocalCache$LoadingValueReference.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ReferenceEntry getEntry() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.cache.LocalCache$ValueReference copyFor(java.lang.ref.ReferenceQueue arg0, java.lang.Object arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
