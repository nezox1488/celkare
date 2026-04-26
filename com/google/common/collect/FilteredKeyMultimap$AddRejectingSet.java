package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredKeyMultimap$AddRejectingSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredKeyMultimap$AddRejectingSet extends com.google.common.collect.ForwardingSet {

    // ========== ПОЛЯ ==========
    final java.lang.Object key;

    // ========== МЕТОДЫ ==========

    FilteredKeyMultimap$AddRejectingSet(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingSet.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Key does not satisfy predicate..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Key does not satisfy predicate..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Set delegate() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
