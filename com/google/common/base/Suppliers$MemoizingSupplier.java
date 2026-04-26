package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Suppliers$MemoizingSupplier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Suppliers$MemoizingSupplier implements com.google.common.base.Supplier, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Supplier delegate;
    volatile transient boolean initialized;
    transient java.lang.Object value;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Suppliers$MemoizingSupplier(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Suppliers$MemoizingSupplier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.base.Suppliers$MemoizingSupplier.initialized, com.google.common.base.Suppliers$MemoizingSupplier.delegate, com.google.common.base.Suppliers$MemoizingSupplier.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Suppliers.memoize(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Suppliers$MemoizingSupplier.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
