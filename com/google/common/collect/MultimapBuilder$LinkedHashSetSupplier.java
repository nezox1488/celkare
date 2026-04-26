package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MultimapBuilder$LinkedHashSetSupplier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MultimapBuilder$LinkedHashSetSupplier implements com.google.common.base.Supplier, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final int expectedValuesPerKey;

    // ========== МЕТОДЫ ==========

    MultimapBuilder$LinkedHashSetSupplier(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "expectedValuesPerKey"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.CollectPreconditions.checkNonnegative
        // Доступ к полям: com.google.common.collect.MultimapBuilder$LinkedHashSetSupplier.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set get() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets.newLinkedHashSetWithExpectedSize
        // Доступ к полям: com.google.common.collect.MultimapBuilder$LinkedHashSetSupplier.expectedValuesPerKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MultimapBuilder$LinkedHashSetSupplier.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
