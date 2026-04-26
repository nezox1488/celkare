package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractMultimap implements com.google.common.collect.Multimap {

    // ========== ПОЛЯ ==========
    private transient java.util.Collection entries;
    private transient java.util.Set keySet;
    private transient com.google.common.collect.Multiset keys;
    private transient java.util.Collection values;
    private transient java.util.Map asMap;

    // ========== МЕТОДЫ ==========

    AbstractMultimap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractMultimap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, java.util.Map.get, java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, java.util.Map.get, java.util.Collection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMultimap.get, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.isEmpty, com.google.common.collect.AbstractMultimap.get, java.util.Collection.addAll, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.Multimap.entries, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.AbstractMultimap.removeAll, com.google.common.collect.AbstractMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.createEntries
        // Доступ к полям: com.google.common.collect.AbstractMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createEntries() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.AbstractMultimap$EntrySet.<init>, com.google.common.collect.AbstractMultimap$Entries.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Iterator entryIterator();

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.entryIterator, com.google.common.collect.AbstractMultimap.size, java.util.Spliterators.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.createKeySet
        // Доступ к полям: com.google.common.collect.AbstractMultimap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, com.google.common.collect.Maps$KeySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.createKeys
        // Доступ к полям: com.google.common.collect.AbstractMultimap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Multiset createKeys() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$Keys.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.createValues
        // Доступ к полям: com.google.common.collect.AbstractMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMultimap$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator valueIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMultimap.entries, java.util.Collection.iterator, com.google.common.collect.Maps.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator valueSpliterator() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractMultimap.valueIterator, com.google.common.collect.AbstractMultimap.size, java.util.Spliterators.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractMultimap.createAsMap
        // Доступ к полям: com.google.common.collect.AbstractMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Map createAsMap();

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimaps.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, java.util.Map.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMultimap.asMap, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
