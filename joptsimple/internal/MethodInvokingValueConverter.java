package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/MethodInvokingValueConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class MethodInvokingValueConverter implements joptsimple.ValueConverter {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.Method method;
    private final java.lang.Class clazz;

    // ========== МЕТОДЫ ==========

    MethodInvokingValueConverter(java.lang.reflect.Method arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: joptsimple.internal.MethodInvokingValueConverter.method, joptsimple.internal.MethodInvokingValueConverter.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: joptsimple.internal.Reflection.invoke, java.lang.Class.cast
        // Доступ к полям: joptsimple.internal.MethodInvokingValueConverter.clazz, joptsimple.internal.MethodInvokingValueConverter.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class valueType() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.internal.MethodInvokingValueConverter.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String valuePattern() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
