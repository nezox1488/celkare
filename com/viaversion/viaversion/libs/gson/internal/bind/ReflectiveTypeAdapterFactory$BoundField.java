package com.viaversion.viaversion.libs.gson.internal.bind;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/bind/ReflectiveTypeAdapterFactory$BoundField.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class ReflectiveTypeAdapterFactory$BoundField {

    // ========== ПОЛЯ ==========
    final java.lang.String name;
    final java.lang.String fieldName;
    final boolean serialized;
    final boolean deserialized;

    // ========== МЕТОДЫ ==========

    protected ReflectiveTypeAdapterFactory$BoundField(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.name, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.fieldName, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.serialized, com.viaversion.viaversion.libs.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.deserialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException;

    abstract void readIntoArray(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, int arg1, java.lang.Object[] arg2) throws java.io.IOException, com.viaversion.viaversion.libs.gson.JsonParseException;

    abstract void readIntoField(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException;

}
