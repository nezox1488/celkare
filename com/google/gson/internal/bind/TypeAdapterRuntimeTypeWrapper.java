package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/TypeAdapterRuntimeTypeWrapper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class TypeAdapterRuntimeTypeWrapper extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.google.gson.Gson context;
    private final com.google.gson.TypeAdapter delegate;
    private final java.lang.reflect.Type type;

    // ========== МЕТОДЫ ==========

    TypeAdapterRuntimeTypeWrapper(com.google.gson.Gson arg0, com.google.gson.TypeAdapter arg1, java.lang.reflect.Type arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.context, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.TypeAdapter.read
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.getRuntimeTypeIfMoreSpecific, com.google.gson.reflect.TypeToken.get, com.google.gson.Gson.getAdapter, com.google.gson.TypeAdapter.write
        // Доступ к полям: com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.type, com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.reflect.Type getRuntimeTypeIfMoreSpecific(java.lang.reflect.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
