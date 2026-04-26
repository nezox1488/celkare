package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$DescendingMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Maps$DescendingMap extends com.google.common.collect.ForwardingMap implements java.util.NavigableMap {

    // ========== ПОЛЯ ==========
    private transient java.util.Comparator comparator;
    private transient java.util.Set entrySet;
    private transient java.util.NavigableSet navigableKeySet;

    // ========== МЕТОДЫ ==========

    Maps$DescendingMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.util.NavigableMap forward();

    protected final java.util.Map delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.comparator, com.google.common.collect.Ordering.natural, com.google.common.collect.Maps$DescendingMap.reverse
        // Доступ к полям: com.google.common.collect.Maps$DescendingMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.Ordering reverse(java.util.Comparator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.lastKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.firstKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lowerEntry(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.higherEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lowerKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.higherKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry floorEntry(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.ceilingEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floorKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.ceilingKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry ceilingEntry(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.floorEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceilingKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.floorKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry higherEntry(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.lowerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higherKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.lowerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry firstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.pollLastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.pollFirstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap descendingMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.createEntrySet
        // Доступ к полям: com.google.common.collect.Maps$DescendingMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Iterator entryIterator();

    java.util.Set createEntrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap$1EntrySetImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.navigableKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet navigableKeySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Maps$NavigableKeySet.<init>
        // Доступ к полям: com.google.common.collect.Maps$DescendingMap.navigableKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.navigableKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.subMap, java.util.NavigableMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.tailMap, java.util.NavigableMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.forward, java.util.NavigableMap.headMap, java.util.NavigableMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.standardToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$DescendingMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
