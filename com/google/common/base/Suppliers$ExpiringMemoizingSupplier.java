package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Suppliers$ExpiringMemoizingSupplier.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Suppliers$ExpiringMemoizingSupplier implements com.google.common.base.Supplier, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Supplier delegate;
    final long durationNanos;
    volatile transient java.lang.Object value;
    volatile transient long expirationNanos;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Suppliers$ExpiringMemoizingSupplier(com.google.common.base.Supplier arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.TimeUnit.toNanos, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.base.Suppliers$ExpiringMemoizingSupplier.delegate, com.google.common.base.Suppliers$ExpiringMemoizingSupplier.durationNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() {
        // Байткод инструкций: 70
        // Вызовы методов: com.google.common.base.Platform.systemNanoTime, com.google.common.base.Supplier.get и другие...
        // Доступ к полям: com.google.common.base.Suppliers$ExpiringMemoizingSupplier.expirationNanos, com.google.common.base.Suppliers$ExpiringMemoizingSupplier.delegate, com.google.common.base.Suppliers$ExpiringMemoizingSupplier.value, com.google.common.base.Suppliers$ExpiringMemoizingSupplier.durationNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Suppliers.memoizeWithExpiratio...", ", ", ", NANOS)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Suppliers$ExpiringMemoizingSupplier.delegate, com.google.common.base.Suppliers$ExpiringMemoizingSupplier.durationNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
