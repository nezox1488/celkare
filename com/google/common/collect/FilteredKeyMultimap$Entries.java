package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredKeyMultimap$Entries.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FilteredKeyMultimap$Entries extends com.google.common.collect.ForwardingCollection {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.FilteredKeyMultimap this$0;

    // ========== МЕТОДЫ ==========

    FilteredKeyMultimap$Entries(com.google.common.collect.FilteredKeyMultimap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$Entries.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Multimap.entries, com.google.common.collect.FilteredKeyMultimap.entryPredicate, com.google.common.collect.Collections2.filter
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$Entries.this$0, com.google.common.collect.FilteredKeyMultimap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.common.collect.Multimap.containsKey, com.google.common.base.Predicate.apply, java.util.Map$Entry.getValue, com.google.common.collect.Multimap.remove
        // Доступ к полям: com.google.common.collect.FilteredKeyMultimap$Entries.this$0, com.google.common.collect.FilteredKeyMultimap.unfiltered, com.google.common.collect.FilteredKeyMultimap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FilteredKeyMultimap$Entries.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
