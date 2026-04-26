package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultimap$AsMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractMapBasedMultimap$AsMap extends com.google.common.collect.Maps$ViewCachingAbstractMap {

    // ========== ПОЛЯ ==========
    final transient java.util.Map submap;
    final com.google.common.collect.AbstractMapBasedMultimap this$0;

    // ========== МЕТОДЫ ==========

    AbstractMapBasedMultimap$AsMap(com.google.common.collect.AbstractMapBasedMultimap arg0, java.util.Map arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Maps$ViewCachingAbstractMap.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0, com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set createEntrySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$AsMap$AsMapEntries.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps.safeContainsKey
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.Maps.safeGet, com.google.common.collect.AbstractMapBasedMultimap.wrapCollection
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap, com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.keySet
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Collection remove(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.remove, com.google.common.collect.AbstractMapBasedMultimap.createCollection, java.util.Collection.addAll, com.google.common.collect.AbstractMapBasedMultimap.access$200, java.util.Collection.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap, com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.equals
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.hashCode
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.access$000, com.google.common.collect.AbstractMapBasedMultimap.clear, com.google.common.collect.AbstractMapBasedMultimap$AsMap$AsMapIterator.<init>, com.google.common.collect.Iterators.clear
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.submap, com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map$Entry wrapEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.google.common.collect.AbstractMapBasedMultimap.wrapCollection, com.google.common.collect.Maps.immutableEntry
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$AsMap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$AsMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$AsMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
