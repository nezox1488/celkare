package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredEntryMultimap$Keys$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredEntryMultimap$Keys$1 extends com.google.common.collect.Multisets$EntrySet {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.FilteredEntryMultimap$Keys this$1;

    // ========== МЕТОДЫ ==========

    FilteredEntryMultimap$Keys$1(com.google.common.collect.FilteredEntryMultimap$Keys arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multisets$EntrySet.<init>
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap$Keys$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.Multiset multiset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap$Keys$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap$Keys.entryIterator
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap$Keys$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap.keySet, java.util.Set.size
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap$Keys$1.this$1, com.google.common.collect.FilteredEntryMultimap$Keys.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean removeEntriesIf(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.FilteredEntryMultimap$Keys$1$1.<init>, com.google.common.collect.FilteredEntryMultimap.removeEntriesIf
        // Доступ к полям: com.google.common.collect.FilteredEntryMultimap$Keys$1.this$1, com.google.common.collect.FilteredEntryMultimap$Keys.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.collect.FilteredEntryMultimap$Keys$1.removeEntriesIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.base.Predicates.not, com.google.common.collect.FilteredEntryMultimap$Keys$1.removeEntriesIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
