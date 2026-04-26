package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Suppliers$NonSerializableMemoizingSupplier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Suppliers$NonSerializableMemoizingSupplier implements com.google.common.base.Supplier {

    // ========== ПОЛЯ ==========
    volatile com.google.common.base.Supplier delegate;
    volatile boolean initialized;
    java.lang.Object value;

    // ========== МЕТОДЫ ==========

    Suppliers$NonSerializableMemoizingSupplier(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.initialized, com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.delegate, com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Suppliers.memoize(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
