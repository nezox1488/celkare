package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FilteredMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface FilteredMultimap implements com.google.common.collect.Multimap {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.collect.Multimap unfiltered();

    public abstract com.google.common.base.Predicate entryPredicate();

}
