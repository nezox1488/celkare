package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Interners$StrongInterner.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Interners$StrongInterner implements com.google.common.collect.Interner {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ConcurrentMap map;

    // ========== МЕТОДЫ ==========

    private Interners$StrongInterner(com.google.common.collect.MapMaker arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.MapMaker.makeMap
        // Доступ к полям: com.google.common.collect.Interners$StrongInterner.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object intern(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: com.google.common.collect.Interners$StrongInterner.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Interners$StrongInterner(com.google.common.collect.MapMaker arg0, com.google.common.collect.Interners$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Interners$StrongInterner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
