package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Interners$WeakInterner.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Interners$WeakInterner implements com.google.common.collect.Interner {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.MapMakerInternalMap map;

    // ========== МЕТОДЫ ==========

    private Interners$WeakInterner(com.google.common.collect.MapMaker arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.MapMaker.weakKeys, com.google.common.base.Equivalence.equals, com.google.common.collect.MapMaker.keyEquivalence, com.google.common.collect.MapMaker.makeCustomMap
        // Доступ к полям: com.google.common.collect.Interners$WeakInterner.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object intern(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.getEntry, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap.putIfAbsent
        // Доступ к полям: com.google.common.collect.Interners$WeakInterner.map, com.google.common.collect.Interners$WeakInterner$Dummy.VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Interners$WeakInterner(com.google.common.collect.MapMaker arg0, com.google.common.collect.Interners$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Interners$WeakInterner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
