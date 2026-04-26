package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/HashMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HashMultimap extends com.google.common.collect.AbstractSetMultimap {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_VALUES_PER_KEY = 2;
    transient int expectedValuesPerKey;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.HashMultimap create() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.HashMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.HashMultimap create(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.HashMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.HashMultimap create(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HashMultimap() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.HashMap.<init>, com.google.common.collect.AbstractSetMultimap.<init>
        // Доступ к полям: com.google.common.collect.HashMultimap.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HashMultimap(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.Maps.newHashMapWithExpectedSize, com.google.common.collect.AbstractSetMultimap.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.HashMultimap.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HashMultimap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Multimap.keySet, java.util.Set.size, com.google.common.collect.Maps.newHashMapWithExpectedSize, com.google.common.collect.AbstractSetMultimap.<init>, com.google.common.collect.HashMultimap.putAll
        // Доступ к полям: com.google.common.collect.HashMultimap.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Set createCollection() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets.newHashSetWithExpectedSize
        // Доступ к полям: com.google.common.collect.HashMultimap.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.Serialization.writeMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.Serialization.readCount, com.google.common.collect.Maps.newHashMap, com.google.common.collect.HashMultimap.setMap, com.google.common.collect.Serialization.populateMultimap
        // Доступ к полям: com.google.common.collect.HashMultimap.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.asMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.util.Collection createCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.HashMultimap.createCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.containsEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
