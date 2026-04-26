package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/TypeUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class TypeUtil {

    // ========== МЕТОДЫ ==========

    private TypeUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List getAllDeclaredFields(java.lang.Class arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.Class.getDeclaredFields, java.util.List.add, java.lang.Class.getSuperclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAssignable(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 149
        // Строковые константы: "No left hand side type provide...", "No right hand side type provid..."
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.Object.equals, java.lang.Class.isAssignableFrom, java.lang.reflect.ParameterizedType.getRawType, java.lang.Class.isArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isParameterizedAssignable(java.lang.reflect.ParameterizedType arg0, java.lang.reflect.ParameterizedType arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.Object.equals, java.lang.reflect.ParameterizedType.getActualTypeArguments, org.apache.logging.log4j.core.util.TypeUtil.isWildcardAssignable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isWildcardAssignable(java.lang.reflect.WildcardType arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 208
        // Вызовы методов: org.apache.logging.log4j.core.util.TypeUtil.getEffectiveUpperBounds, org.apache.logging.log4j.core.util.TypeUtil.getEffectiveLowerBounds, org.apache.logging.log4j.core.util.TypeUtil.isBoundAssignable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.reflect.Type[] getEffectiveUpperBounds(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.reflect.WildcardType.getUpperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type[] getEffectiveLowerBounds(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.reflect.WildcardType.getLowerBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isBoundAssignable(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.util.TypeUtil.isAssignable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
