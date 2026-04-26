package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ArrayTable$ArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ArrayTable$ArrayMap extends com.google.common.collect.Maps$IteratorBasedAbstractMap {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableMap keyIndex;

    // ========== МЕТОДЫ ==========

    private ArrayTable$ArrayMap(com.google.common.collect.ImmutableMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.<init>
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getKey(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableMap.keySet, com.google.common.collect.ImmutableSet.asList, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.String getKeyRole();

    abstract java.lang.Object getValue(int arg0);

    abstract java.lang.Object setValue(int arg0, java.lang.Object arg1);

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.size
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMap.isEmpty
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Map$Entry getEntry(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ArrayTable$ArrayMap.size, com.google.common.base.Preconditions.checkElementIndex, com.google.common.collect.ArrayTable$ArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable$ArrayMap.size, com.google.common.collect.ArrayTable$ArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ArrayTable$ArrayMap.size, com.google.common.collect.CollectSpliterators.indexed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableMap.containsKey
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue, com.google.common.collect.ArrayTable$ArrayMap.getValue
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 36
        // Строковые константы: " ", " not in "
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.StringBuilder.<init>, com.google.common.collect.ArrayTable$ArrayMap.getKeyRole, java.lang.StringBuilder.append, com.google.common.collect.ImmutableMap.keySet
        // Доступ к полям: com.google.common.collect.ArrayTable$ArrayMap.keyIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ArrayTable$ArrayMap(com.google.common.collect.ImmutableMap arg0, com.google.common.collect.ArrayTable$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ArrayTable$ArrayMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
