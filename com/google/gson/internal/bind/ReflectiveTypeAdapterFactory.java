package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ReflectiveTypeAdapterFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReflectiveTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {

    // ========== ПОЛЯ ==========
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.google.gson.FieldNamingStrategy fieldNamingPolicy;
    private final com.google.gson.internal.Excluder excluder;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    // ========== МЕТОДЫ ==========

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor arg0, com.google.gson.FieldNamingStrategy arg1, com.google.gson.internal.Excluder arg2, com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.fieldNamingPolicy, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.excluder, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.jsonAdapterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean excludeField(java.lang.reflect.Field arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.excludeField
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.excluder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean excludeField(java.lang.reflect.Field arg0, boolean arg1, com.google.gson.internal.Excluder arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.reflect.Field.getType, com.google.gson.internal.Excluder.excludeClass, com.google.gson.internal.Excluder.excludeField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.List getFieldNames(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.reflect.Field.getAnnotation, com.google.gson.FieldNamingStrategy.translateName, java.util.Collections.singletonList, com.google.gson.annotations.SerializedName.value, com.google.gson.annotations.SerializedName.alternate и другие...
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.fieldNamingPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.TypeAdapter create(com.google.gson.Gson arg0, com.google.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.reflect.TypeToken.getRawType, java.lang.Class.isAssignableFrom, com.google.gson.internal.ConstructorConstructor.get, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.getBoundFields, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.<init>
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField createBoundField(com.google.gson.Gson arg0, java.lang.reflect.Field arg1, java.lang.String arg2, com.google.gson.reflect.TypeToken arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.gson.reflect.TypeToken.getRawType, com.google.gson.internal.Primitives.isPrimitive, java.lang.reflect.Field.getAnnotation, com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory.getTypeAdapter, com.google.gson.Gson.getAdapter и другие...
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.jsonAdapterFactory, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.constructorConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getBoundFields(com.google.gson.Gson arg0, com.google.gson.reflect.TypeToken arg1, java.lang.Class arg2) {
        // Байткод инструкций: 144
        // Строковые константы: " declares multiple JSON fields..."
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.lang.Class.isInterface, com.google.gson.reflect.TypeToken.getType, java.lang.Class.getDeclaredFields, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.excludeField и другие...
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
