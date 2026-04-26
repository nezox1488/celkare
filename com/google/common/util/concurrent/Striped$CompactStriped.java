package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Striped$CompactStriped.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Striped$CompactStriped extends com.google.common.util.concurrent.Striped$PowerOfTwoStriped {

    // ========== ПОЛЯ ==========
    private final java.lang.Object[] array;

    // ========== МЕТОДЫ ==========

    private Striped$CompactStriped(int arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Stripes must be <= 2^30)"
        // Числовые константы: 1073741824
        // Вызовы методов: com.google.common.util.concurrent.Striped$PowerOfTwoStriped.<init>, com.google.common.base.Preconditions.checkArgument, com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.util.concurrent.Striped$CompactStriped.mask, com.google.common.util.concurrent.Striped$CompactStriped.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAt(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.util.concurrent.Striped$CompactStriped.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.util.concurrent.Striped$CompactStriped.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Striped$CompactStriped(int arg0, com.google.common.base.Supplier arg1, com.google.common.util.concurrent.Striped$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.Striped$CompactStriped.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
