package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Striped$LargeLazyStriped.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Striped$LargeLazyStriped extends com.google.common.util.concurrent.Striped$PowerOfTwoStriped {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ConcurrentMap locks;
    final com.google.common.base.Supplier supplier;
    final int size;

    // ========== МЕТОДЫ ==========

    Striped$LargeLazyStriped(int arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.<init>, com.google.common.collect.MapMaker.<init>, com.google.common.collect.MapMaker.weakValues, com.google.common.collect.MapMaker.makeMap
        // Доступ к полям: com.google.common.util.concurrent.Striped$LargeLazyStriped.mask, com.google.common.util.concurrent.Striped$LargeLazyStriped.size, com.google.common.util.concurrent.Striped$LargeLazyStriped.supplier, com.google.common.util.concurrent.Striped$LargeLazyStriped.locks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAt(int arg0) {
        // Байткод инструкций: 36
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.util.concurrent.Striped$LargeLazyStriped.size, com.google.common.base.Preconditions.checkElementIndex, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentMap.get, com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.util.concurrent.Striped$LargeLazyStriped.size, com.google.common.util.concurrent.Striped$LargeLazyStriped.locks, com.google.common.util.concurrent.Striped$LargeLazyStriped.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.Striped$LargeLazyStriped.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
