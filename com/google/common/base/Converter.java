package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Converter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Converter implements com.google.common.base.Function {

    // ========== ПОЛЯ ==========
    private final boolean handleNullAutomatically;
    private transient com.google.common.base.Converter reverse;

    // ========== МЕТОДЫ ==========

    protected Converter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Converter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Converter(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.base.Converter.handleNullAutomatically
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object doForward(java.lang.Object arg0);

    protected abstract java.lang.Object doBackward(java.lang.Object arg0);

    public final java.lang.Object convert(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Converter.correctedDoForward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object correctedDoForward(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Converter.doForward, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Converter.handleNullAutomatically
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object correctedDoBackward(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Converter.doBackward, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Converter.handleNullAutomatically
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable convertAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "fromIterable"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Converter$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Converter reverse() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Converter$ReverseConverter.<init>
        // Доступ к полям: com.google.common.base.Converter.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Converter andThen(com.google.common.base.Converter arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Converter.doAndThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Converter doAndThen(com.google.common.base.Converter arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Converter$ConverterComposition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object apply(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Converter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.base.Converter from(com.google.common.base.Function arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Converter$FunctionBasedConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Converter identity() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Converter$IdentityConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
