package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ReflectiveTypeAdapterFactory$Adapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class ReflectiveTypeAdapterFactory$Adapter extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    final java.util.Map boundFields;

    // ========== МЕТОДЫ ==========

    ReflectiveTypeAdapterFactory$Adapter(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.nullValue, com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginObject, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 66
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextNull, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.createAccumulator, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginObject, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.NULL, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter.boundFields, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.deserialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Object createAccumulator();

    abstract void readField(java.lang.Object arg0, com.viaversion.viaversion.libs.gson.stream.JsonReader arg1, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField arg2) throws java.lang.IllegalAccessException, java.io.IOException;

    abstract java.lang.Object finalize(java.lang.Object arg0);

}
