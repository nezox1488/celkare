package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/TreeTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class TreeTypeAdapter extends com.viaversion.viaversion.libs.gson.internal.bind.SerializationDelegatingTypeAdapter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.gson.JsonSerializer serializer;
    private final com.viaversion.viaversion.libs.gson.JsonDeserializer deserializer;
    final com.viaversion.viaversion.libs.gson.Gson gson;
    private final com.viaversion.viaversion.libs.gson.reflect.TypeToken typeToken;
    private final com.viaversion.viaversion.libs.gson.TypeAdapterFactory skipPast;
    private final com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter$GsonContextImpl context;
    private final boolean nullSafe;
    private volatile com.viaversion.viaversion.libs.gson.TypeAdapter delegate;

    // ========== МЕТОДЫ ==========

    public TreeTypeAdapter(com.viaversion.viaversion.libs.gson.JsonSerializer arg0, com.viaversion.viaversion.libs.gson.JsonDeserializer arg1, com.viaversion.viaversion.libs.gson.Gson arg2, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg3, com.viaversion.viaversion.libs.gson.TypeAdapterFactory arg4, boolean arg5) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.SerializationDelegatingTypeAdapter.<init>, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter$GsonContextImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.context, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.serializer, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.deserializer, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.gson, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.typeToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TreeTypeAdapter(com.viaversion.viaversion.libs.gson.JsonSerializer arg0, com.viaversion.viaversion.libs.gson.JsonDeserializer arg1, com.viaversion.viaversion.libs.gson.Gson arg2, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg3, com.viaversion.viaversion.libs.gson.TypeAdapterFactory arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.delegate, com.viaversion.viaversion.libs.gson.TypeAdapter.read, com.viaversion.viaversion.libs.gson.internal.Streams.parse, com.viaversion.viaversion.libs.gson.JsonElement.isJsonNull, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.deserializer, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.nullSafe, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.typeToken, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.delegate, com.viaversion.viaversion.libs.gson.TypeAdapter.write, com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType, com.viaversion.viaversion.libs.gson.JsonSerializer.serialize
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.serializer, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.nullSafe, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.typeToken, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.gson.TypeAdapter delegate() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson.getDelegateAdapter
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.delegate, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.gson, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.skipPast, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.typeToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter getSerializationDelegate() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.delegate
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter.serializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.TypeAdapterFactory newFactory(com.viaversion.viaversion.libs.gson.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.TypeAdapterFactory newFactoryWithMatchRawType(com.viaversion.viaversion.libs.gson.reflect.TypeToken arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.TypeAdapterFactory newTypeHierarchyFactory(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.TreeTypeAdapter$SingleTypeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
