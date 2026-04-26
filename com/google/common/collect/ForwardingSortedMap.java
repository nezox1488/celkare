package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingSortedMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingSortedMap extends com.google.common.collect.ForwardingMap implements java.util.SortedMap {

    // ========== МЕТОДЫ ==========

    protected ForwardingSortedMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.SortedMap delegate();

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.firstKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.lastKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate, java.util.SortedMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int unsafeCompare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.comparator, java.lang.Comparable.compareTo, java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardContainsKey(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.SortedMap.tailMap, java.util.SortedMap.firstKey, com.google.common.collect.ForwardingSortedMap.unsafeCompare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.SortedMap standardSubMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "fromKey must be <= toKey"
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.unsafeCompare, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ForwardingSortedMap.tailMap, java.util.SortedMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSortedMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
