package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LinkedHashMultimap extends com.google.common.collect.AbstractSetMultimap {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_KEY_CAPACITY = 16;
    private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
    static final double VALUE_SET_LOAD_FACTOR = 1.0;
    transient int valueSetCapacity;
    private transient com.google.common.collect.LinkedHashMultimap$ValueEntry multimapHeaderEntry;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.LinkedHashMultimap create() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedHashMultimap create(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Maps.capacity, com.google.common.collect.LinkedHashMultimap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.LinkedHashMultimap create(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Multimap.keySet, java.util.Set.size, com.google.common.collect.LinkedHashMultimap.create, com.google.common.collect.LinkedHashMultimap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void succeedsInValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0, com.google.common.collect.LinkedHashMultimap$ValueSetLink arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSetLink.setSuccessorInValueSet, com.google.common.collect.LinkedHashMultimap$ValueSetLink.setPredecessorInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void succeedsInMultimap(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0, com.google.common.collect.LinkedHashMultimap$ValueEntry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueEntry.setSuccessorInMultimap, com.google.common.collect.LinkedHashMultimap$ValueEntry.setPredecessorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void deleteFromValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSetLink.getPredecessorInValueSet, com.google.common.collect.LinkedHashMultimap$ValueSetLink.getSuccessorInValueSet, com.google.common.collect.LinkedHashMultimap.succeedsInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void deleteFromMultimap(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueEntry.getPredecessorInMultimap, com.google.common.collect.LinkedHashMultimap$ValueEntry.getSuccessorInMultimap, com.google.common.collect.LinkedHashMultimap.succeedsInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LinkedHashMultimap(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "expectedValuesPerKey"
        // Вызовы методов: java.util.LinkedHashMap.<init>, com.google.common.collect.AbstractSetMultimap.<init>, com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.LinkedHashMultimap$ValueEntry.<init>, com.google.common.collect.LinkedHashMultimap.succeedsInMultimap
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.valueSetCapacity, com.google.common.collect.LinkedHashMultimap.multimapHeaderEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Set createCollection() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedHashSet.<init>
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.valueSetCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createCollection(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet.<init>
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.valueSetCapacity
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

    public java.util.Set entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.entries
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

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.entries, java.util.Spliterators.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator valueIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.entryIterator, com.google.common.collect.Maps.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator valueSpliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.entrySpliterator, com.google.common.collect.CollectSpliterators.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.clear, com.google.common.collect.LinkedHashMultimap.succeedsInMultimap
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.multimapHeaderEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.LinkedHashMultimap.keySet, java.util.Set.size, java.io.ObjectOutputStream.writeInt, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 74
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.LinkedHashMultimap$ValueEntry.<init>, com.google.common.collect.LinkedHashMultimap.succeedsInMultimap, java.io.ObjectInputStream.readInt, java.util.LinkedHashMap.<init> и другие...
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.multimapHeaderEntry, com.google.common.collect.LinkedHashMultimap.valueSetCapacity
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

    public java.util.Set removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.removeAll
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

    public java.util.Collection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.replaceValues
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
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.createCollection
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

    static void access$200(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0, com.google.common.collect.LinkedHashMultimap$ValueSetLink arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.succeedsInValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.LinkedHashMultimap$ValueEntry access$300(com.google.common.collect.LinkedHashMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap.multimapHeaderEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$400(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0, com.google.common.collect.LinkedHashMultimap$ValueEntry arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.succeedsInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.deleteFromValueSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(com.google.common.collect.LinkedHashMultimap$ValueEntry arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.deleteFromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
