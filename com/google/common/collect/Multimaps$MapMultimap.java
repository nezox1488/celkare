package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$MapMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$MapMultimap extends com.google.common.collect.AbstractMultimap implements com.google.common.collect.SetMultimap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.Map map;
    private static final long serialVersionUID = 7845222491160860175;

    // ========== МЕТОДЫ ==========

    Multimaps$MapMultimap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsValue
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.Maps.immutableEntry, java.util.Set.contains
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap$1.<init>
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

    public java.util.Set replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.Maps.immutableEntry, java.util.Set.remove
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.HashSet.<init>, java.util.Map.containsKey, java.util.Map.remove, java.util.Set.add
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.values
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entries() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.entrySet
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$AsMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.hashCode
        // Доступ к полям: com.google.common.collect.Multimaps$MapMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap.replaceValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multimaps$MapMultimap.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
