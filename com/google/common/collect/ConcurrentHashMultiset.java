package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ConcurrentHashMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ConcurrentHashMultiset extends com.google.common.collect.AbstractMultiset implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final transient java.util.concurrent.ConcurrentMap countMap;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.ConcurrentHashMultiset create() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>, com.google.common.collect.ConcurrentHashMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ConcurrentHashMultiset create(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.create, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ConcurrentHashMultiset create(java.util.concurrent.ConcurrentMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ConcurrentHashMultiset(java.util.concurrent.ConcurrentMap arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "the backing map (%s) must be e..."
        // Вызовы методов: com.google.common.collect.AbstractMultiset.<init>, java.util.concurrent.ConcurrentMap.isEmpty, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.snapshot, java.util.List.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.snapshot, java.util.List.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List snapshot() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.size, com.google.common.collect.Lists.newArrayListWithExpectedSize, com.google.common.collect.ConcurrentHashMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "occurences", "Overflow adding ", " occurrences to a count of "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ConcurrentHashMultiset.count, com.google.common.collect.CollectPreconditions.checkPositive, com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.<init> и другие...
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "occurences"
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset.count, com.google.common.collect.CollectPreconditions.checkPositive, com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.get, java.lang.Math.max и другие...
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeExactly(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "occurences"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkPositive, com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.atomic.AtomicInteger.compareAndSet, java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "count"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent и другие...
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 109
        // Строковые константы: "oldCount", "newCount"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Maps.safeGet, java.util.concurrent.atomic.AtomicInteger.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent и другие...
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Set createElementSet() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ConcurrentMap.keySet, com.google.common.collect.ConcurrentHashMultiset$1.<init>
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set createEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int distinctElements() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.isEmpty
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ConcurrentHashMultiset$2.<init>, com.google.common.collect.ConcurrentHashMultiset$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, com.google.common.collect.Serialization$FieldSetter.set
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset$FieldSettersHolder.COUNT_MAP_FIELD_SETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultiset.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.ConcurrentMap access$100(com.google.common.collect.ConcurrentHashMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ConcurrentHashMultiset.countMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
