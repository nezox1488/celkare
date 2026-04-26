package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/Reflection.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Reflection {

    // ========== МЕТОДЫ ==========

    private Reflection() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static joptsimple.ValueConverter findConverter(java.lang.Class arg0) {
        // Байткод инструкций: 31
        // Строковые константы: " is not a value type"
        // Вызовы методов: joptsimple.internal.Classes.wrapperOf, joptsimple.internal.Reflection.valueOfConverter, joptsimple.internal.Reflection.constructorConverter, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static joptsimple.ValueConverter valueOfConverter(java.lang.Class arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "valueOf"
        // Вызовы методов: java.lang.Class.getMethod, joptsimple.internal.Reflection.meetsConverterRequirements, joptsimple.internal.MethodInvokingValueConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static joptsimple.ValueConverter constructorConverter(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Class.getConstructor, joptsimple.internal.ConstructorInvokingValueConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object instantiate(java.lang.reflect.Constructor arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.reflect.Constructor.newInstance, joptsimple.internal.Reflection.reflectionException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object invoke(java.lang.reflect.Method arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.reflect.Method.invoke, joptsimple.internal.Reflection.reflectionException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object convertWith(joptsimple.ValueConverter arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: joptsimple.ValueConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean meetsConverterRequirements(java.lang.reflect.Method arg0, java.lang.Class arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Method.getModifiers, java.lang.reflect.Modifier.isPublic, java.lang.reflect.Modifier.isStatic, java.lang.reflect.Method.getReturnType, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.RuntimeException reflectionException(java.lang.Exception arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: joptsimple.internal.ReflectionException.<init>, java.lang.Exception.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
