package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$FilteredKeyMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$FilteredKeyMap extends com.google.common.collect.Maps$AbstractFilteredMap {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Predicate keyPredicate;

    // ========== МЕТОДЫ ==========

    Maps$FilteredKeyMap(java.util.Map arg0, com.google.common.base.Predicate arg1, com.google.common.base.Predicate arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Maps$AbstractFilteredMap.<init>
        // Доступ к полям: com.google.common.collect.Maps$FilteredKeyMap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set createEntrySet() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.entrySet, com.google.common.collect.Sets.filter
        // Доступ к полям: com.google.common.collect.Maps$FilteredKeyMap.unfiltered, com.google.common.collect.Maps$FilteredKeyMap.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.keySet, com.google.common.collect.Sets.filter
        // Доступ к полям: com.google.common.collect.Maps$FilteredKeyMap.unfiltered, com.google.common.collect.Maps$FilteredKeyMap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.containsKey, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.Maps$FilteredKeyMap.unfiltered, com.google.common.collect.Maps$FilteredKeyMap.keyPredicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
