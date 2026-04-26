package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/AbstractInvocationHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractInvocationHandler implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object[] NO_ARGS;

    // ========== МЕТОДЫ ==========

    public AbstractInvocationHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 86
        // Строковые константы: "hashCode", "equals", "toString"
        // Вызовы методов: java.lang.reflect.Method.getName, java.lang.String.equals, com.google.common.reflect.AbstractInvocationHandler.hashCode, java.lang.Integer.valueOf, java.lang.reflect.Method.getParameterTypes и другие...
        // Доступ к полям: com.google.common.reflect.AbstractInvocationHandler.NO_ARGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object handleInvocation(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable;

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isProxyOfSameInterfaces(java.lang.Object arg0, java.lang.Class arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Class.isInstance, java.lang.Object.getClass, java.lang.reflect.Proxy.isProxyClass, java.lang.Class.getInterfaces, java.util.Arrays.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
