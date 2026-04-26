package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Suppliers.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Suppliers {

    // ========== МЕТОДЫ ==========

    private Suppliers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.base.Supplier compose(com.google.common.base.Function arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Suppliers$SupplierComposition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Supplier memoize(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Suppliers$MemoizingSupplier.<init>, com.google.common.base.Suppliers$NonSerializableMemoizingSupplier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Supplier memoizeWithExpiration(com.google.common.base.Supplier arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Suppliers$ExpiringMemoizingSupplier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Supplier ofInstance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Suppliers$SupplierOfInstance.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Supplier synchronizedSupplier(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Suppliers$ThreadSafeSupplier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Function supplierFunction() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.base.Suppliers$SupplierFunctionImpl.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
