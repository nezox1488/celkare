package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$UnmodifiableMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$UnmodifiableMultimap extends com.google.common.collect.ForwardingMultimap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multimap delegate;
    transient java.util.Collection entries;
    transient com.google.common.collect.Multiset keys;
    transient java.util.Set keySet;
    transient java.util.Collection values;
    transient java.util.Map map;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Multimaps$UnmodifiableMultimap(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.collect.Multimap delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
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

    public java.util.Map asMap() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Multimap.asMap, com.google.common.collect.Multimaps$UnmodifiableMultimap$1.<init>, com.google.common.collect.Maps.transformValues, java.util.Collections.unmodifiableMap
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.map, com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multimap.entries, com.google.common.collect.Multimaps.access$100
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.entries, com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multimap.get, com.google.common.collect.Multimaps.access$000
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset keys() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multimap.keys, com.google.common.collect.Multisets.unmodifiableMultiset
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.keys, com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multimap.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.keySet, com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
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
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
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

    public java.util.Collection values() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multimap.values, java.util.Collections.unmodifiableCollection
        // Доступ к полям: com.google.common.collect.Multimaps$UnmodifiableMultimap.values, com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps$UnmodifiableMultimap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
