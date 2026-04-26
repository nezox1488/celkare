package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$UnmodifiableNavigableMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$UnmodifiableNavigableMap extends com.google.common.collect.ForwardingSortedMap implements java.util.NavigableMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableMap delegate;
    private transient com.google.common.collect.Maps$UnmodifiableNavigableMap descendingMap;

    // ========== МЕТОДЫ ==========

    Maps$UnmodifiableNavigableMap(java.util.NavigableMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Maps$UnmodifiableNavigableMap(java.util.NavigableMap arg0, com.google.common.collect.Maps$UnmodifiableNavigableMap arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate, com.google.common.collect.Maps$UnmodifiableNavigableMap.descendingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.SortedMap delegate() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSortedMap
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lowerEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.NavigableMap.lowerEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lowerKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.lowerKey
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry floorEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.NavigableMap.floorEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floorKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.floorKey
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry ceilingEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.NavigableMap.ceilingEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceilingKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.ceilingKey
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry higherEntry(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.NavigableMap.higherEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higherKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.higherKey
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry firstEntry() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.firstEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry lastEntry() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.lastEntry, com.google.common.collect.Maps.access$800
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Map$Entry pollFirstEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Map$Entry pollLastEntry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap descendingMap() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.NavigableMap.descendingMap, com.google.common.collect.Maps$UnmodifiableNavigableMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.descendingMap, com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.navigableKeySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet navigableKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.navigableKeySet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.NavigableMap.descendingKeySet, com.google.common.collect.Sets.unmodifiableNavigableSet
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableMap.subMap, com.google.common.collect.Maps.unmodifiableNavigableMap
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableMap.headMap, com.google.common.collect.Maps.unmodifiableNavigableMap
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableMap.tailMap, com.google.common.collect.Maps.unmodifiableNavigableMap
        // Доступ к полям: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$UnmodifiableNavigableMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
