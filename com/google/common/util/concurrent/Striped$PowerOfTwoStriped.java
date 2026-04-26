package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Striped$PowerOfTwoStriped.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Striped$PowerOfTwoStriped extends com.google.common.util.concurrent.Striped {

    // ========== ПОЛЯ ==========
    final int mask;

    // ========== МЕТОДЫ ==========

    Striped$PowerOfTwoStriped(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Stripes must be positive"
        // Числовые константы: 1073741824
        // Вызовы методов: com.google.common.util.concurrent.Striped.<init>, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.Striped.access$200
        // Доступ к полям: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int indexFor(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.hashCode, com.google.common.util.concurrent.Striped.access$300
        // Доступ к полям: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.indexFor, com.google.common.util.concurrent.Striped$PowerOfTwoStriped.getAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
