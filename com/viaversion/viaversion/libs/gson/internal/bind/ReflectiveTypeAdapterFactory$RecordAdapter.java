package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ReflectiveTypeAdapterFactory$RecordAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ReflectiveTypeAdapterFactory$RecordAdapter extends com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter {

    // ========== ПОЛЯ ==========
    static final java.util.Map PRIMITIVE_DEFAULTS;
    private final java.lang.reflect.Constructor constructor;
    private final java.lang.Object[] constructorArgsDefaults;
    private final java.util.Map componentIndices;

    // ========== МЕТОДЫ ==========

    ReflectiveTypeAdapterFactory$RecordAdapter(java.lang.Class arg0, java.util.Map arg1, boolean arg2) {
        // Байткод инструкций: 75
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.getCanonicalRecordConstructor, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.access$000, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.makeAccessible и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.componentIndices, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.constructor, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.constructorArgsDefaults, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.PRIMITIVE_DEFAULTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map primitiveDefaults() {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Byte.valueOf, java.util.Map.put, java.lang.Short.valueOf, java.lang.Integer.valueOf и другие...
        // Доступ к полям: java.lang.Byte.TYPE, java.lang.Short.TYPE, java.lang.Integer.TYPE, java.lang.Long.TYPE, java.lang.Float.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object[] createAccumulator() {
        // Байткод инструкций: 5
        // Вызовы методов: [Ljava.lang.Object;.clone
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.constructorArgsDefaults
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void readField(java.lang.Object[] arg0, com.viaversion.viaversion.libs.gson.stream.JsonReader arg1, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField arg2) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Could not find the index in th...", "' for field with name '", "', unable to determine which a..."
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.constructorToString, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.componentIndices, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.fieldName, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object finalize(java.lang.Object[] arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Failed to invoke constructor '", "' with args ", "Failed to invoke constructor '" и еще 1
        // Вызовы методов: java.lang.reflect.Constructor.newInstance, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.createExceptionForUnexpectedIllegalAccess, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.constructorToString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object finalize(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void readField(java.lang.Object arg0, com.viaversion.viaversion.libs.gson.stream.JsonReader arg1, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField arg2) throws java.lang.IllegalAccessException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.readField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object createAccumulator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter.createAccumulator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
