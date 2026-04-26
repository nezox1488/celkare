package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/TreeTypeAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class TreeTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.google.gson.JsonSerializer serializer;
    private final com.google.gson.JsonDeserializer deserializer;
    private final com.google.gson.Gson gson;
    private final com.google.gson.reflect.TypeToken typeToken;
    private final com.google.gson.TypeAdapterFactory skipPast;
    private final com.google.gson.internal.bind.TreeTypeAdapter$GsonContextImpl context;
    private com.google.gson.TypeAdapter delegate;

    // ========== МЕТОДЫ ==========

    public TreeTypeAdapter(com.google.gson.JsonSerializer arg0, com.google.gson.JsonDeserializer arg1, com.google.gson.Gson arg2, com.google.gson.reflect.TypeToken arg3, com.google.gson.TypeAdapterFactory arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.gson.TypeAdapter.<init>, com.google.gson.internal.bind.TreeTypeAdapter$GsonContextImpl.<init>
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter.context, com.google.gson.internal.bind.TreeTypeAdapter.serializer, com.google.gson.internal.bind.TreeTypeAdapter.deserializer, com.google.gson.internal.bind.TreeTypeAdapter.gson, com.google.gson.internal.bind.TreeTypeAdapter.typeToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.gson.internal.bind.TreeTypeAdapter.delegate, com.google.gson.TypeAdapter.read, com.google.gson.internal.Streams.parse, com.google.gson.JsonElement.isJsonNull, com.google.gson.reflect.TypeToken.getType
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter.deserializer, com.google.gson.internal.bind.TreeTypeAdapter.typeToken, com.google.gson.internal.bind.TreeTypeAdapter.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.gson.internal.bind.TreeTypeAdapter.delegate, com.google.gson.TypeAdapter.write, com.google.gson.stream.JsonWriter.nullValue, com.google.gson.reflect.TypeToken.getType, com.google.gson.JsonSerializer.serialize
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter.serializer, com.google.gson.internal.bind.TreeTypeAdapter.typeToken, com.google.gson.internal.bind.TreeTypeAdapter.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.gson.TypeAdapter delegate() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.gson.Gson.getDelegateAdapter
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter.delegate, com.google.gson.internal.bind.TreeTypeAdapter.gson, com.google.gson.internal.bind.TreeTypeAdapter.skipPast, com.google.gson.internal.bind.TreeTypeAdapter.typeToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.TypeAdapterFactory newFactory(com.google.gson.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.TypeAdapterFactory newFactoryWithMatchRawType(com.google.gson.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.gson.reflect.TypeToken.getType, com.google.gson.reflect.TypeToken.getRawType, com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.TypeAdapterFactory newTypeHierarchyFactory(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.gson.Gson access$100(com.google.gson.internal.bind.TreeTypeAdapter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.bind.TreeTypeAdapter.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
