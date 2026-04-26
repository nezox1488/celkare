package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Parameter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Parameter implements java.lang.reflect.AnnotatedElement {

    // ========== ПОЛЯ ==========
    private final com.google.common.reflect.Invokable declaration;
    private final int position;
    private final com.google.common.reflect.TypeToken type;
    private final com.google.common.collect.ImmutableList annotations;

    // ========== МЕТОДЫ ==========

    Parameter(com.google.common.reflect.Invokable arg0, int arg1, com.google.common.reflect.TypeToken arg2, java.lang.annotation.Annotation[] arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.ImmutableList.copyOf
        // Доступ к полям: com.google.common.reflect.Parameter.declaration, com.google.common.reflect.Parameter.position, com.google.common.reflect.Parameter.type, com.google.common.reflect.Parameter.annotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.reflect.TypeToken getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.Parameter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.reflect.Invokable getDeclaringInvokable() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.Parameter.declaration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAnnotationPresent(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.reflect.Parameter.getAnnotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.annotation.Annotation getAnnotation(java.lang.Class arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Class.isInstance
        // Доступ к полям: com.google.common.reflect.Parameter.annotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation[] getAnnotations() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Parameter.getDeclaredAnnotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation[] getAnnotationsByType(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Parameter.getDeclaredAnnotationsByType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.toArray
        // Доступ к полям: com.google.common.reflect.Parameter.annotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation getDeclaredAnnotation(java.lang.Class arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.FluentIterable.from, com.google.common.collect.FluentIterable.filter, com.google.common.collect.FluentIterable.first, com.google.common.base.Optional.orNull
        // Доступ к полям: com.google.common.reflect.Parameter.annotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation[] getDeclaredAnnotationsByType(java.lang.Class arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.FluentIterable.from, com.google.common.collect.FluentIterable.filter, com.google.common.collect.FluentIterable.toArray
        // Доступ к полям: com.google.common.reflect.Parameter.annotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.reflect.Invokable.equals
        // Доступ к полям: com.google.common.reflect.Parameter.position, com.google.common.reflect.Parameter.declaration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.Parameter.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: " arg"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.reflect.Parameter.type, com.google.common.reflect.Parameter.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
