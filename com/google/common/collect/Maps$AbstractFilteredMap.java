package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$AbstractFilteredMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Maps$AbstractFilteredMap extends com.google.common.collect.Maps$ViewCachingAbstractMap {

    // ========== ПОЛЯ ==========
    final java.util.Map unfiltered;
    final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    Maps$AbstractFilteredMap(java.util.Map arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered, com.google.common.collect.Maps$AbstractFilteredMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean apply(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps.immutableEntry, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Maps$AbstractFilteredMap.apply, com.google.common.base.Preconditions.checkArgument, java.util.Map.put
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, com.google.common.collect.Maps$AbstractFilteredMap.apply
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.get, com.google.common.collect.Maps$AbstractFilteredMap.apply
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps$AbstractFilteredMap.entrySet, java.util.Set.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Maps$AbstractFilteredMap.containsKey, java.util.Map.remove
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$FilteredMapValues.<init>
        // Доступ к полям: com.google.common.collect.Maps$AbstractFilteredMap.unfiltered, com.google.common.collect.Maps$AbstractFilteredMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
