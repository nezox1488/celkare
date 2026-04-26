package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeResolver$TypeMappingIntrospector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TypeResolver$TypeMappingIntrospector extends com.google.common.reflect.TypeVisitor {

    // ========== ПОЛЯ ==========
    private static final com.google.common.reflect.TypeResolver$WildcardCapturer wildcardCapturer;
    private final java.util.Map mappings;

    // ========== МЕТОДЫ ==========

    private TypeResolver$TypeMappingIntrospector() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeVisitor.<init>, com.google.common.collect.Maps.newHashMap
        // Доступ к полям: com.google.common.reflect.TypeResolver$TypeMappingIntrospector.mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ImmutableMap getTypeMappings(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.reflect.TypeResolver$TypeMappingIntrospector.<init>, com.google.common.reflect.TypeResolver$WildcardCapturer.capture, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.visit, com.google.common.collect.ImmutableMap.copyOf
        // Доступ к полям: com.google.common.reflect.TypeResolver$TypeMappingIntrospector.wildcardCapturer, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void visitClass(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Class.getGenericSuperclass, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.visit, java.lang.Class.getGenericInterfaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.reflect.ParameterizedType.getRawType, java.lang.Class.getTypeParameters, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.google.common.base.Preconditions.checkState, com.google.common.reflect.TypeResolver$TypeVariableKey.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.TypeVariable.getBounds, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.WildcardType.getUpperBounds, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void map(com.google.common.reflect.TypeResolver$TypeVariableKey arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Map.containsKey, com.google.common.reflect.TypeResolver$TypeVariableKey.equalsType, com.google.common.reflect.TypeResolver$TypeVariableKey.forLookup, java.util.Map.remove, java.util.Map.get
        // Доступ к полям: com.google.common.reflect.TypeResolver$TypeMappingIntrospector.mappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
