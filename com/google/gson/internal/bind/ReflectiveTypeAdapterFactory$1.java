package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ReflectiveTypeAdapterFactory$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ReflectiveTypeAdapterFactory$1 extends com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField {

    // ========== ПОЛЯ ==========
    final java.lang.reflect.Field val$field;
    final boolean val$jsonAdapterPresent;
    final com.google.gson.TypeAdapter val$typeAdapter;
    final com.google.gson.Gson val$context;
    final com.google.gson.reflect.TypeToken val$fieldType;
    final boolean val$isPrimitive;
    final com.google.gson.internal.bind.ReflectiveTypeAdapterFactory this$0;

    // ========== МЕТОДЫ ==========

    ReflectiveTypeAdapterFactory$1(com.google.gson.internal.bind.ReflectiveTypeAdapterFactory arg0, java.lang.String arg1, boolean arg2, boolean arg3, java.lang.reflect.Field arg4, boolean arg5, com.google.gson.TypeAdapter arg6, com.google.gson.Gson arg7, com.google.gson.reflect.TypeToken arg8, boolean arg9) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.<init>
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.this$0, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$jsonAdapterPresent, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$typeAdapter, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.reflect.Field.get, com.google.gson.reflect.TypeToken.getType, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.<init>, com.google.gson.TypeAdapter.write
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$jsonAdapterPresent, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$typeAdapter, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$context, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$fieldType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void read(com.google.gson.stream.JsonReader arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.gson.TypeAdapter.read, java.lang.reflect.Field.set
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$typeAdapter, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$isPrimitive, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean writeField(java.lang.Object arg0) throws java.io.IOException, java.lang.IllegalAccessException {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.reflect.Field.get
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.serialized, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1.val$field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
