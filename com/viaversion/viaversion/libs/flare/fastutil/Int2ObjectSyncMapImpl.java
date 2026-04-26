package com.viaversion.viaversion.libs.flare.fastutil;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/fastutil/Int2ObjectSyncMapImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2ObjectSyncMapImpl extends com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap implements com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final transient java.lang.Object lock;
    private volatile transient com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap read;
    private volatile transient boolean amended;
    private transient com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap dirty;
    private transient int misses;
    private final transient java.util.function.IntFunction function;
    private transient com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$EntrySetView entrySet;

    // ========== МЕТОДЫ ==========

    Int2ObjectSyncMapImpl(java.util.function.IntFunction arg0, int arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Initial capacity must be great..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>, java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.util.function.IntFunction.apply
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.function, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promote, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.values, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promote, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.values, com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.exists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "defaultValue"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.getOr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry getEntry(int arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.missLocked и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 149
        // Строковые константы: "mappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.computeIfAbsent, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1) {
        // Байткод инструкций: 149
        // Строковые константы: "mappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.computeIfAbsentPrimitive, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "remappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.computeIfPresent, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 151
        // Строковые константы: "remappingFunction"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.compute, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.current и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 124
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.setIfAbsent, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.operation, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$InsertionResult.previous и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 119
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.trySet, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.tryUnexpungeAndSet и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.missLocked, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.clear и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.replace, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.missLocked и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "value"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.tryReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean replace(int arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "oldValue", "newValue"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.getEntry, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "action"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promote, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "map"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "function"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promote, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.size, java.util.function.IntFunction.apply
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.function, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet int2ObjectEntrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl$EntrySetView.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void promote() {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promoteLocked
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void missLocked() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.size, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promoteLocked
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.misses, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void promoteLocked() {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.amended, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.misses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dirtyLocked() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.size, java.util.function.IntFunction.apply, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMaps.fastForEach
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.function, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$dirtyLocked$0(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$Entry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$Entry.getValue, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap$ExpungingEntry.tryExpunge, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$Entry.getIntKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.promote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap access$100(com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMapImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
