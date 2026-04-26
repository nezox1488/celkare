package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Invokable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Invokable extends com.google.common.reflect.Element implements java.lang.reflect.GenericDeclaration {

    // ========== МЕТОДЫ ==========

    Invokable(java.lang.reflect.AccessibleObject arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.reflect.Invokable from(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.Invokable$MethodInvokable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.reflect.Invokable from(java.lang.reflect.Constructor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.Invokable$ConstructorInvokable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean isOverridable();

    public abstract boolean isVarArgs();

    public final java.lang.Object invoke(java.lang.Object arg0, java.lang.Object[] arg1) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.reflect.Invokable.invokeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.TypeToken getReturnType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Invokable.getGenericReturnType, com.google.common.reflect.TypeToken.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableList getParameters() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.reflect.Invokable.getGenericParameterTypes, com.google.common.reflect.Invokable.getParameterAnnotations, com.google.common.collect.ImmutableList.builder, com.google.common.reflect.TypeToken.of, com.google.common.reflect.Parameter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableList getExceptionTypes() {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.ImmutableList.builder, com.google.common.reflect.Invokable.getGenericExceptionTypes, com.google.common.reflect.TypeToken.of, com.google.common.collect.ImmutableList$Builder.add, com.google.common.collect.ImmutableList$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.Invokable returning(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeToken.of, com.google.common.reflect.Invokable.returning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.reflect.Invokable returning(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Invokable is known to return ", ", not "
        // Вызовы методов: com.google.common.reflect.Invokable.getReturnType, com.google.common.reflect.TypeToken.isSupertypeOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Class getDeclaringClass() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Element.getDeclaringClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.reflect.TypeToken getOwnerType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Invokable.getDeclaringClass, com.google.common.reflect.TypeToken.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Object invokeInternal(java.lang.Object arg0, java.lang.Object[] arg1) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException;

    abstract java.lang.reflect.Type[] getGenericParameterTypes();

    abstract java.lang.reflect.Type[] getGenericExceptionTypes();

    abstract java.lang.annotation.Annotation[][] getParameterAnnotations();

    abstract java.lang.reflect.Type getGenericReturnType();

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Element.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Element.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Element.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
