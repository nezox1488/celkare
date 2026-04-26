package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ReflectiveTypeAdapterFactory$1.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ReflectiveTypeAdapterFactory$1 extends com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField {

    // ========== ПОЛЯ ==========
    final boolean val$blockInaccessible;
    final java.lang.reflect.Method val$accessor;
    final java.lang.reflect.Field val$field;
    final boolean val$jsonAdapterPresent;
    final com.viaversion.viaversion.libs.gson.TypeAdapter val$typeAdapter;
    final com.viaversion.viaversion.libs.gson.Gson val$context;
    final com.viaversion.viaversion.libs.gson.reflect.TypeToken val$fieldType;
    final boolean val$isPrimitive;
    final boolean val$isStaticFinalField;
    final com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory this$0;

    // ========== МЕТОДЫ ==========

    ReflectiveTypeAdapterFactory$1(com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3, boolean arg4, boolean arg5, java.lang.reflect.Method arg6, java.lang.reflect.Field arg7, boolean arg8, com.viaversion.viaversion.libs.gson.TypeAdapter arg9, com.viaversion.viaversion.libs.gson.Gson arg10, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg11, boolean arg12, boolean arg13) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.this$0, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$blockInaccessible, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$accessor, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$jsonAdapterPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException {
        // Байткод инструкций: 99
        // Строковые константы: "Accessor ", " threw exception"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.access$000, java.lang.reflect.Method.invoke, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.serialized, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$blockInaccessible, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$accessor, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void readIntoArray(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, int arg1, java.lang.Object[] arg2) throws java.io.IOException, com.viaversion.viaversion.libs.gson.JsonParseException {
        // Байткод инструкций: 34
        // Строковые константы: "null is not allowed as value f...", "' of primitive type; at path "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.stream.JsonReader.getPath, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$typeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$isPrimitive, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.fieldName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void readIntoField(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException {
        // Байткод инструкций: 48
        // Строковые константы: "Cannot set value of 'static fi..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.read, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory.access$000, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$typeAdapter, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$isPrimitive, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$blockInaccessible, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$isStaticFinalField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
