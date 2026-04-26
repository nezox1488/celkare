package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Synchronized$SynchronizedMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Synchronized$SynchronizedMultimap extends com.google.common.collect.Synchronized$SynchronizedObject implements com.google.common.collect.Multimap {

    // ========== ПОЛЯ ==========
    transient java.util.Set keySet;
    transient java.util.Collection valuesCollection;
    transient java.util.Collection entries;
    transient java.util.Map asMap;
    transient com.google.common.collect.Multiset keys;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    com.google.common.collect.Multimap delegate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedObject.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Synchronized$SynchronizedMultimap(com.google.common.collect.Multimap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.size
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.isEmpty
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.containsKey
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.containsValue
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.containsEntry
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.get, com.google.common.collect.Synchronized.access$400
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.put
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.putAll
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.putAll
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.replaceValues
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.remove
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.removeAll
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.clear
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.keySet, com.google.common.collect.Synchronized.access$300
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex, com.google.common.collect.Synchronized$SynchronizedMultimap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.values, com.google.common.collect.Synchronized.access$500
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex, com.google.common.collect.Synchronized$SynchronizedMultimap.valuesCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.entries, com.google.common.collect.Synchronized.access$400
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex, com.google.common.collect.Synchronized$SynchronizedMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.forEach
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.asMap, com.google.common.collect.Synchronized$SynchronizedAsMap.<init>
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex, com.google.common.collect.Synchronized$SynchronizedMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.keys, com.google.common.collect.Synchronized.multiset
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex, com.google.common.collect.Synchronized$SynchronizedMultimap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.equals
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate, com.google.common.collect.Multimap.hashCode
        // Доступ к полям: com.google.common.collect.Synchronized$SynchronizedMultimap.mutex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Synchronized$SynchronizedMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
