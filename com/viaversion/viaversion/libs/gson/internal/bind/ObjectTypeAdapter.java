package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ObjectTypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ObjectTypeAdapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.gson.TypeAdapterFactory DOUBLE_FACTORY;
    private final com.viaversion.viaversion.libs.gson.Gson gson;
    private final com.viaversion.viaversion.libs.gson.ToNumberStrategy toNumberStrategy;

    // ========== МЕТОДЫ ==========

    private ObjectTypeAdapter(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.ToNumberStrategy arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.gson, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.toNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.libs.gson.TypeAdapterFactory newFactory(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.TypeAdapterFactory getFactory(com.viaversion.viaversion.libs.gson.ToNumberStrategy arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.newFactory
        // Доступ к полям: com.viaversion.viaversion.libs.gson.ToNumberPolicy.DOUBLE, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.DOUBLE_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object tryBeginNesting(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, com.viaversion.viaversion.libs.gson.stream.JsonToken arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonToken.ordinal, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginArray, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginObject, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter$2.$SwitchMap$com$google$gson$stream$JsonToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object readTerminal(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, com.viaversion.viaversion.libs.gson.stream.JsonToken arg1) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Unexpected token: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonToken.ordinal, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, com.viaversion.viaversion.libs.gson.ToNumberStrategy.readNumber, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextBoolean, java.lang.Boolean.valueOf
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter$2.$SwitchMap$com$google$gson$stream$JsonToken, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.toNumberStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 108
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.tryBeginNesting, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.readTerminal, java.util.ArrayDeque.<init>, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, java.lang.Object.getClass, com.viaversion.viaversion.libs.gson.Gson.getAdapter, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginObject, com.viaversion.viaversion.libs.gson.stream.JsonWriter.endObject
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectTypeAdapter(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.ToNumberStrategy arg1, com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.ObjectTypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
