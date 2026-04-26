package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LinkedHashMultiset extends com.google.common.collect.AbstractMapBasedMultiset {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.LinkedHashMultiset create() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedHashMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedHashMultiset create(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedHashMultiset create(java.lang.Iterable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Multisets.inferDistinctElements, com.google.common.collect.LinkedHashMultiset.create, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LinkedHashMultiset() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedHashMap.<init>, com.google.common.collect.AbstractMapBasedMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LinkedHashMultiset(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.newLinkedHashMapWithExpectedSize, com.google.common.collect.AbstractMapBasedMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.Serialization.writeMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.Serialization.readCount, java.util.LinkedHashMap.<init>, com.google.common.collect.LinkedHashMultiset.setBackingMap, com.google.common.collect.Serialization.populateMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.setCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachEntry(java.util.function.ObjIntConsumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.forEachEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.setCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
