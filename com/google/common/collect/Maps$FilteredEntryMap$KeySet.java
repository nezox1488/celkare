package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$FilteredEntryMap$KeySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$FilteredEntryMap$KeySet extends com.google.common.collect.Maps$KeySet {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Maps$FilteredEntryMap this$0;

    // ========== МЕТОДЫ ==========

    Maps$FilteredEntryMap$KeySet(com.google.common.collect.Maps$FilteredEntryMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Maps$KeySet.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryMap$KeySet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Maps$FilteredEntryMap.containsKey, java.util.Map.remove
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryMap$KeySet.this$0, com.google.common.collect.Maps$FilteredEntryMap.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeIf(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.Maps.keyPredicateOnEntries, com.google.common.base.Predicates.and, com.google.common.collect.Iterables.removeIf
        // Доступ к полям: com.google.common.collect.Maps$FilteredEntryMap$KeySet.this$0, com.google.common.collect.Maps$FilteredEntryMap.unfiltered, com.google.common.collect.Maps$FilteredEntryMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.collect.Maps$FilteredEntryMap$KeySet.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.base.Predicates.not, com.google.common.collect.Maps$FilteredEntryMap$KeySet.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$FilteredEntryMap$KeySet.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$FilteredEntryMap$KeySet.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
