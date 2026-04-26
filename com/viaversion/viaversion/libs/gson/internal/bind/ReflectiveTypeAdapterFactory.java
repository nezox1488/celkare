package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ReflectiveTypeAdapterFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ReflectiveTypeAdapterFactory implements com.viaversion.viaversion.libs.gson.TypeAdapterFactory {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.viaversion.viaversion.libs.gson.FieldNamingStrategy fieldNamingPolicy;
    private final com.viaversion.viaversion.libs.gson.internal.Excluder excluder;
    private final com.viaversion.viaversion.libs.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    private final java.util.List reflectionFilters;

    // ========== МЕТОДЫ ==========

    public ReflectiveTypeAdapterFactory(com.viaversion.viaversion.libs.gson.internal.ConstructorConstructor arg0, com.viaversion.viaversion.libs.gson.FieldNamingStrategy arg1, com.viaversion.viaversion.libs.gson.internal.Excluder arg2, com.viaversion.viaversion.libs.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory arg3, java.util.List arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.fieldNamingPolicy, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.excluder, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.jsonAdapterFactory, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.reflectionFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean includeField(java.lang.reflect.Field arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.reflect.Field.getType, com.viaversion.viaversion.libs.gson.internal.Excluder.excludeClass, com.viaversion.viaversion.libs.gson.internal.Excluder.excludeField
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.List getFieldNames(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.reflect.Field.getAnnotation, com.viaversion.viaversion.libs.gson.FieldNamingStrategy.translateName, java.util.Collections.singletonList, com.viaversion.viaversion.libs.gson.annotations.SerializedName.value, com.viaversion.viaversion.libs.gson.annotations.SerializedName.alternate
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.fieldNamingPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter create(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "ReflectionAccessFilter does no...", ". Register a TypeAdapter for t..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, java.lang.Class.isAssignableFrom, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.getFilterResult, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.reflectionFilters, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.BLOCK_ALL, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkAccessible(java.lang.Object arg0, java.lang.reflect.AccessibleObject arg1) {
        // Байткод инструкций: 31
        // Строковые константы: " is not accessible and Reflect..."
        // Вызовы методов: java.lang.reflect.Member.getModifiers, java.lang.reflect.Modifier.isStatic, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.canAccess, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField createBoundField(com.viaversion.viaversion.libs.gson.Gson arg0, java.lang.reflect.Field arg1, java.lang.reflect.Method arg2, java.lang.String arg3, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg4, boolean arg5, boolean arg6, boolean arg7) {
        // Байткод инструкций: 74
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, com.viaversion.viaversion.libs.gson.internal.Primitives.isPrimitive, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic, java.lang.reflect.Modifier.isFinal и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.jsonAdapterFactory, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getBoundFields(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1, java.lang.Class arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 245
        // Строковые константы: "ReflectionAccessFilter does no...", " (supertype of ", "). Register a TypeAdapter for ..." и еще 3
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.lang.Class.isInterface, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType, java.lang.Class.getDeclaredFields, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.getFilterResult и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.reflectionFilters, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.BLOCK_ALL, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.lang.Object arg0, java.lang.reflect.AccessibleObject arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.checkAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
