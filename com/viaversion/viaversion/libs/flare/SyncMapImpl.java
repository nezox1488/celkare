package com.viaversion.viaversion.libs.flare;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/SyncMapImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SyncMapImpl extends java.util.AbstractMap implements com.viaversion.viaversion.libs.flare.SyncMap {

    // ========== ПОЛЯ ==========
    private final transient java.lang.Object lock;
    private volatile transient java.util.Map read;
    private volatile transient boolean amended;
    private transient java.util.Map dirty;
    private transient int misses;
    private final transient java.util.function.IntFunction function;
    private transient com.viaversion.viaversion.libs.flare.SyncMapImpl$EntrySetView entrySet;

    // ========== МЕТОДЫ ==========

    SyncMapImpl(java.util.function.IntFunction arg0, int arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Initial capacity must be great..."
        // Вызовы методов: java.util.AbstractMap.<init>, java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.util.function.IntFunction.apply
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.function, com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.promote, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.promote, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.exists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "defaultValue"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.SyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.getOr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry getEntry(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMapImpl.missLocked и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 149
        // Строковые константы: "mappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.computeIfAbsent, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "remappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.computeIfPresent, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 150
        // Строковые константы: "remappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.compute, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 124
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.setIfAbsent, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.SyncMap$InsertionResult.previous и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 119
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.trySet, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.tryUnexpungeAndSet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Map.get, java.util.Map.remove, com.viaversion.viaversion.libs.flare.SyncMapImpl.missLocked, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.clear и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.replace, java.util.Map.remove, com.viaversion.viaversion.libs.flare.SyncMapImpl.missLocked и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.SyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.tryReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "oldValue", "newValue"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.SyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "action"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.SyncMapImpl.promote, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "function"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.SyncMapImpl.promote, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.size, java.util.function.IntFunction.apply
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.lock, com.viaversion.viaversion.libs.flare.SyncMapImpl.function, com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntrySetView.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void promote() {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.promoteLocked
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.amended, com.viaversion.viaversion.libs.flare.SyncMapImpl.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void missLocked() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.flare.SyncMapImpl.promoteLocked
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.misses, com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void promoteLocked() {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.read, com.viaversion.viaversion.libs.flare.SyncMapImpl.amended, com.viaversion.viaversion.libs.flare.SyncMapImpl.misses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dirtyLocked() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map.size, java.util.function.IntFunction.apply, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.SyncMapImpl.function, com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.viaversion.viaversion.libs.flare.SyncMapImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl.promote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$100(com.viaversion.viaversion.libs.flare.SyncMapImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
