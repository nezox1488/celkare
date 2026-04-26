package com.viaversion.viaversion.libs.flare.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/fastutil/Int2ObjectSyncMapImpl$ExpungingEntryImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2ObjectSyncMapImpl$ExpungingEntryImpl implements com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater UPDATER;
    private static final java.lang.Object EXPUNGED;
    private volatile java.lang.Object value;

    // ========== МЕТОДЫ ==========

    Int2ObjectSyncMapImpl$ExpungingEntryImpl(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean exists() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOr(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult setIfAbsent(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$InsertionResultImpl.<init>, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfAbsent(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$InsertionResultImpl.<init>, java.util.function.IntFunction.apply, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfAbsentPrimitive(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$InsertionResultImpl.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.containsKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.get, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$InsertionResultImpl.<init>, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$InsertionResultImpl.<init>, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void set(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.set
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.equals, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clear() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySet(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object tryReplace(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean tryExpunge() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryUnexpungeAndSet(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryUnexpungeAndCompute(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.function.IntFunction.apply, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryUnexpungeAndComputePrimitive(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.containsKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.get, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryUnexpungeAndCompute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, java.util.function.BiFunction.apply, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.value, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.EXPUNGED, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$ExpungingEntryImpl.UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
