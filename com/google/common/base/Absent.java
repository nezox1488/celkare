package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Absent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Absent extends com.google.common.base.Optional {

    // ========== ПОЛЯ ==========
    static final com.google.common.base.Absent INSTANCE;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    static com.google.common.base.Optional withType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Absent.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Absent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Optional.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPresent() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() {
        // Байткод инструкций: 5
        // Строковые константы: "Optional.get() cannot be calle..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object method4(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "use Optional.orNull() instead ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional method4(com.google.common.base.Optional arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object method4(com.google.common.base.Supplier arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "use Optional.orNull() instead ..."
        // Вызовы методов: com.google.common.base.Supplier.get, com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object orNull() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set asSet() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional transform(com.google.common.base.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Optional.absent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 2
        // Числовые константы: 2040732332
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Optional.absent()"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Absent.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
