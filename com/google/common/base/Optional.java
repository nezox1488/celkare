package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Optional.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Optional implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.base.Optional absent() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.base.Absent.withType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional method7(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Present.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional fromNullable(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Optional.absent, com.google.common.base.Present.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional fromJavaUtil(java.util.Optional arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Optional.orElse, com.google.common.base.Optional.fromNullable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Optional toJavaUtil(com.google.common.base.Optional arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Optional.toJavaUtil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Optional() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isPresent();

    public abstract java.lang.Object get();

    public abstract java.lang.Object method4(java.lang.Object arg0);

    public abstract com.google.common.base.Optional method4(com.google.common.base.Optional arg0);

    public abstract java.lang.Object method4(com.google.common.base.Supplier arg0);

    public abstract java.lang.Object orNull();

    public abstract java.util.Set asSet();

    public abstract com.google.common.base.Optional transform(com.google.common.base.Function arg0);

    public java.util.Optional toJavaUtil() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Optional.orNull, java.util.Optional.ofNullable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public abstract java.lang.String toString();

    public static java.lang.Iterable presentInstances(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Optional$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
