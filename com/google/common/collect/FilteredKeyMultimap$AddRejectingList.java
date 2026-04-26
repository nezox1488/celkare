package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredKeyMultimap$AddRejectingList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredKeyMultimap$AddRejectingList extends com.google.common.collect.ForwardingList {

    // ========== ПОЛЯ ==========
    final java.lang.Object key;

    // ========== МЕТОДЫ ==========

    FilteredKeyMultimap$AddRejectingList(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingList.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Key does not satisfy predicate..."
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Key does not satisfy predicate..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkPositionIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.List delegate() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$AddRejectingList.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
