package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Suppliers$SupplierComposition.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Suppliers$SupplierComposition implements com.google.common.base.Supplier, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Function function;
    final com.google.common.base.Supplier supplier;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Suppliers$SupplierComposition(com.google.common.base.Function arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.base.Suppliers$SupplierComposition.function, com.google.common.base.Suppliers$SupplierComposition.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Supplier.get, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.base.Suppliers$SupplierComposition.function, com.google.common.base.Suppliers$SupplierComposition.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Function.equals, java.lang.Object.equals
        // Доступ к полям: com.google.common.base.Suppliers$SupplierComposition.function, com.google.common.base.Suppliers$SupplierComposition.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.base.Suppliers$SupplierComposition.function, com.google.common.base.Suppliers$SupplierComposition.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Suppliers.compose(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Suppliers$SupplierComposition.function, com.google.common.base.Suppliers$SupplierComposition.supplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
