package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$FilteredMapValues.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Maps$FilteredMapValues extends com.google.common.collect.Maps$Values {

    // ========== ПОЛЯ ==========
    final java.util.Map unfiltered;
    final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    Maps$FilteredMapValues(java.util.Map arg0, java.util.Map arg1, com.google.common.base.Predicate arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Maps$Values.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredMapValues.unfiltered, com.google.common.collect.Maps$FilteredMapValues.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Map.entrySet, com.google.common.base.Predicates.equalTo, com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.base.Predicates.and, com.google.common.collect.Iterables.removeFirstMatching
        // Доступ к полям: com.google.common.collect.Maps$FilteredMapValues.unfiltered, com.google.common.collect.Maps$FilteredMapValues.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeIf(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.Maps.valuePredicateOnEntries, com.google.common.base.Predicates.and, com.google.common.collect.Iterables.removeIf
        // Доступ к полям: com.google.common.collect.Maps$FilteredMapValues.unfiltered, com.google.common.collect.Maps$FilteredMapValues.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.collect.Maps$FilteredMapValues.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.base.Predicates.not, com.google.common.collect.Maps$FilteredMapValues.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Maps$FilteredMapValues.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$FilteredMapValues.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
