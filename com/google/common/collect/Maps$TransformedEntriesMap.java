package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$TransformedEntriesMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$TransformedEntriesMap extends com.google.common.collect.Maps$IteratorBasedAbstractMap {

    // ========== ПОЛЯ ==========
    final java.util.Map fromMap;
    final com.google.common.collect.Maps$EntryTransformer transformer;

    // ========== МЕТОДЫ ==========

    Maps$TransformedEntriesMap(java.util.Map arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap, com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$TransformedEntriesMap.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.get, java.util.Map.containsKey, com.google.common.collect.Maps$EntryTransformer.transformEntry
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap, com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.remove, com.google.common.collect.Maps$EntryTransformer.transformEntry
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap, com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.Maps.asEntryToEntryFunction, com.google.common.collect.Iterators.transform
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap, com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.spliterator, com.google.common.collect.Maps.asEntryToEntryFunction, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap, com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.forEach
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.fromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$forEach$0(java.util.function.BiConsumer arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$EntryTransformer.transformEntry, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.Maps$TransformedEntriesMap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
