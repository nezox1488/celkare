package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeResolver.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TypeResolver {

    // ========== ПОЛЯ ==========
    private final com.google.common.reflect.TypeResolver$TypeTable typeTable;

    // ========== МЕТОДЫ ==========

    public TypeResolver() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.reflect.TypeResolver$TypeTable.<init>
        // Доступ к полям: com.google.common.reflect.TypeResolver.typeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TypeResolver(com.google.common.reflect.TypeResolver$TypeTable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.reflect.TypeResolver.typeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.reflect.TypeResolver accordingTo(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.reflect.TypeResolver.<init>, com.google.common.reflect.TypeResolver$TypeMappingIntrospector.getTypeMappings, com.google.common.reflect.TypeResolver.where
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.reflect.TypeResolver where(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Maps.newHashMap, com.google.common.base.Preconditions.checkNotNull, com.google.common.reflect.TypeResolver.populateTypeMappings, com.google.common.reflect.TypeResolver.where
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.reflect.TypeResolver where(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.reflect.TypeResolver$TypeTable.where, com.google.common.reflect.TypeResolver.<init>
        // Доступ к полям: com.google.common.reflect.TypeResolver.typeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void populateTypeMappings(java.util.Map arg0, java.lang.reflect.Type arg1, java.lang.reflect.Type arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.equals, com.google.common.reflect.TypeResolver$1.<init>, com.google.common.reflect.TypeResolver$1.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.reflect.Type resolveType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.reflect.TypeResolver$TypeTable.resolve, com.google.common.reflect.TypeResolver.resolveParameterizedType, com.google.common.reflect.TypeResolver.resolveGenericArrayType, com.google.common.reflect.TypeResolver.resolveWildcardType
        // Доступ к полям: com.google.common.reflect.TypeResolver.typeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.Type[] resolveTypes(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.reflect.TypeResolver.resolveType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.WildcardType resolveWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.reflect.WildcardType.getLowerBounds, java.lang.reflect.WildcardType.getUpperBounds, com.google.common.reflect.TypeResolver.resolveTypes, com.google.common.reflect.Types$WildcardTypeImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.Type resolveGenericArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeResolver.resolveType, com.google.common.reflect.Types.newArrayType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.reflect.ParameterizedType resolveParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.reflect.ParameterizedType.getOwnerType, com.google.common.reflect.TypeResolver.resolveType, java.lang.reflect.ParameterizedType.getRawType, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.google.common.reflect.TypeResolver.resolveTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object expectArgument(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Строковые константы: " is not a "
        // Вызовы методов: java.lang.Class.cast, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getSimpleName, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.util.Map arg0, java.lang.reflect.Type arg1, java.lang.reflect.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.TypeResolver.populateTypeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object access$100(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeResolver.expectArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TypeResolver(com.google.common.reflect.TypeResolver$TypeTable arg0, com.google.common.reflect.TypeResolver$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeResolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.reflect.Type[] access$300(com.google.common.reflect.TypeResolver arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeResolver.resolveTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
