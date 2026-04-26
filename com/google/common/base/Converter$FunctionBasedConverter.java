package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Converter$FunctionBasedConverter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Converter$FunctionBasedConverter extends com.google.common.base.Converter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Function forwardFunction;
    private final com.google.common.base.Function backwardFunction;

    // ========== МЕТОДЫ ==========

    private Converter$FunctionBasedConverter(com.google.common.base.Function arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Converter.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.forwardFunction, com.google.common.base.Converter$FunctionBasedConverter.backwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object doForward(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.forwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object doBackward(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.backwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Function.equals
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.forwardFunction, com.google.common.base.Converter$FunctionBasedConverter.backwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.forwardFunction, com.google.common.base.Converter$FunctionBasedConverter.backwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "Converter.from(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Converter$FunctionBasedConverter.forwardFunction, com.google.common.base.Converter$FunctionBasedConverter.backwardFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Converter$FunctionBasedConverter(com.google.common.base.Function arg0, com.google.common.base.Function arg1, com.google.common.base.Converter$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Converter$FunctionBasedConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
