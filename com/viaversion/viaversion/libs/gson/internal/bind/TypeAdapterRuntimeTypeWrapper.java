package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/TypeAdapterRuntimeTypeWrapper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TypeAdapterRuntimeTypeWrapper extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.Gson context;
    private final com.viaversion.viaversion.libs.gson.TypeAdapter delegate;
    private final java.lang.reflect.Type type;

    // ========== МЕТОДЫ ==========

    TypeAdapterRuntimeTypeWrapper(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.TypeAdapter arg1, java.lang.reflect.Type arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.context, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.read
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.getRuntimeTypeIfMoreSpecific, com.viaversion.viaversion.libs.gson.reflect.TypeToken.get, com.viaversion.viaversion.libs.gson.Gson.getAdapter, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.isReflective, com.viaversion.viaversion.libs.gson.TypeAdapter.write
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.delegate, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.type, com.viaversion.viaversion.libs.gson.internal.bind.TypeAdapterRuntimeTypeWrapper.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isReflective(com.viaversion.viaversion.libs.gson.TypeAdapter arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.SerializationDelegatingTypeAdapter.getSerializationDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.reflect.Type getRuntimeTypeIfMoreSpecific(java.lang.reflect.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
