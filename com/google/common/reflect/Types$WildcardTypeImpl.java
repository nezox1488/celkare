package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Types$WildcardTypeImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Types$WildcardTypeImpl implements java.lang.reflect.WildcardType, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableList lowerBounds;
    private final com.google.common.collect.ImmutableList upperBounds;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Types$WildcardTypeImpl(java.lang.reflect.Type[] arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "lower bound for wildcard", "upper bound for wildcard"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.reflect.Types.access$200, com.google.common.reflect.Types$JavaVersion.usedInGenericType
        // Доступ к полям: com.google.common.reflect.Types$JavaVersion.CURRENT, com.google.common.reflect.Types$WildcardTypeImpl.lowerBounds, com.google.common.reflect.Types$WildcardTypeImpl.upperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.reflect.Type[] getLowerBounds() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types.access$300
        // Доступ к полям: com.google.common.reflect.Types$WildcardTypeImpl.lowerBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.reflect.Type[] getUpperBounds() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types.access$300
        // Доступ к полям: com.google.common.reflect.Types$WildcardTypeImpl.upperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.reflect.WildcardType.getLowerBounds, java.util.Arrays.asList, com.google.common.collect.ImmutableList.equals, java.lang.reflect.WildcardType.getUpperBounds
        // Доступ к полям: com.google.common.reflect.Types$WildcardTypeImpl.lowerBounds, com.google.common.reflect.Types$WildcardTypeImpl.upperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableList.hashCode
        // Доступ к полям: com.google.common.reflect.Types$WildcardTypeImpl.lowerBounds, com.google.common.reflect.Types$WildcardTypeImpl.upperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 53
        // Строковые константы: "?", " super ", " extends "
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.reflect.Types$WildcardTypeImpl.lowerBounds, com.google.common.reflect.Types$JavaVersion.CURRENT, com.google.common.reflect.Types$WildcardTypeImpl.upperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
