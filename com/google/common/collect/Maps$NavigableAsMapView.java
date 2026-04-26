package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$NavigableAsMapView.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Maps$NavigableAsMapView extends com.google.common.collect.AbstractNavigableMap {

    // ========== ПОЛЯ ==========
    private final java.util.NavigableSet set;
    private final com.google.common.base.Function function;

    // ========== МЕТОДЫ ==========

    Maps$NavigableAsMapView(java.util.NavigableSet arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractNavigableMap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.NavigableMap subMap(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.NavigableSet.subSet, com.google.common.collect.Maps.asMap
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap headMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableSet.headSet, com.google.common.collect.Maps.asMap
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableMap tailMap(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.NavigableSet.tailSet, com.google.common.collect.Maps.asMap
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.comparator
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$NavigableAsMapView.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Collections2.safeContains, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.clear
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.asMapEntryIterator
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.spliterator, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.forEach
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$NavigableAsMapView.descendingMap, java.util.NavigableMap.entrySet, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet navigableKeySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.access$400
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NavigableSet.size
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.NavigableMap descendingMap() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.NavigableSet.descendingSet, com.google.common.collect.Maps.asMap
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.set, com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$forEach$1(java.util.function.BiConsumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map$Entry lambda$entrySpliterator$0(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Function.apply, com.google.common.collect.Maps.immutableEntry
        // Доступ к полям: com.google.common.collect.Maps$NavigableAsMapView.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
