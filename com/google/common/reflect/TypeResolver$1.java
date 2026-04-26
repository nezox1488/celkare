package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeResolver$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TypeResolver$1 extends com.google.common.reflect.TypeVisitor {

    // ========== ПОЛЯ ==========
    final java.util.Map val$mappings;
    final java.lang.reflect.Type val$to;

    // ========== МЕТОДЫ ==========

    TypeResolver$1(java.util.Map arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.reflect.TypeVisitor.<init>
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$mappings, com.google.common.reflect.TypeResolver$1.val$to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.reflect.TypeResolver$TypeVariableKey.<init>, java.util.Map.put
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$mappings, com.google.common.reflect.TypeResolver$1.val$to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "Incompatible type: %s vs. %s"
        // Вызовы методов: java.lang.reflect.WildcardType.getUpperBounds, java.lang.reflect.WildcardType.getLowerBounds, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.TypeResolver.access$000 и другие...
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$to, com.google.common.reflect.TypeResolver$1.val$mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "Inconsistent raw type: %s vs. ...", "%s not compatible with %s"
        // Вызовы методов: com.google.common.reflect.TypeResolver.access$100, java.lang.reflect.ParameterizedType.getOwnerType, com.google.common.reflect.TypeResolver.access$000, java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals и другие...
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$to, com.google.common.reflect.TypeResolver$1.val$mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "%s is not an array type."
        // Вызовы методов: com.google.common.reflect.Types.getComponentType, com.google.common.base.Preconditions.checkArgument, java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeResolver.access$000
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$to, com.google.common.reflect.TypeResolver$1.val$mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitClass(java.lang.Class arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "No type mapping from ", " to "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.reflect.TypeResolver$1.val$to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
