package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$TransformedEntriesMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$TransformedEntriesMultimap extends com.google.common.collect.AbstractMultimap {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multimap fromMultimap;
    final com.google.common.collect.Maps$EntryTransformer transformer;

    // ========== МЕТОДЫ ==========

    Multimaps$TransformedEntriesMultimap(com.google.common.collect.Multimap arg0, com.google.common.collect.Maps$EntryTransformer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap, com.google.common.collect.Multimaps$TransformedEntriesMultimap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Collection transform(java.lang.Object arg0, java.util.Collection arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Maps.asValueToValueFunction, com.google.common.collect.Lists.transform, com.google.common.collect.Collections2.transform
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Multimap.asMap, com.google.common.collect.Multimaps$TransformedEntriesMultimap$1.<init>, com.google.common.collect.Maps.transformEntries
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.clear
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimap.containsKey
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Multimap.entries, java.util.Collection.iterator, com.google.common.collect.Maps.asEntryToEntryFunction, com.google.common.collect.Iterators.transform
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap, com.google.common.collect.Multimaps$TransformedEntriesMultimap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Multimap.get, com.google.common.collect.Multimaps$TransformedEntriesMultimap.transform
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.isEmpty
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.keySet
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.keys
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAll(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$TransformedEntriesMultimap.get, java.util.Collection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Multimap.removeAll, com.google.common.collect.Multimaps$TransformedEntriesMultimap.transform
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimap.size
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.util.Collection createValues() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Multimap.entries, com.google.common.collect.Maps.asEntryToValueFunction, com.google.common.collect.Collections2.transform
        // Доступ к полям: com.google.common.collect.Multimaps$TransformedEntriesMultimap.fromMultimap, com.google.common.collect.Multimaps$TransformedEntriesMultimap.transformer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
