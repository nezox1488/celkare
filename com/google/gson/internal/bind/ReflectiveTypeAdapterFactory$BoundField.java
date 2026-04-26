package com.google.gson.internal.bind;

// Декомпилировано с демаппингом из: com/google/gson/internal/bind/ReflectiveTypeAdapterFactory$BoundField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class ReflectiveTypeAdapterFactory$BoundField {

    // ========== ПОЛЯ ==========
    final java.lang.String name;
    final boolean serialized;
    final boolean deserialized;

    // ========== МЕТОДЫ ==========

    protected ReflectiveTypeAdapterFactory$BoundField(java.lang.String arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.name, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.serialized, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField.deserialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean writeField(java.lang.Object arg0) throws java.io.IOException, java.lang.IllegalAccessException;

    abstract void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException;

    abstract void read(com.google.gson.stream.JsonReader arg0, java.lang.Object arg1) throws java.io.IOException, java.lang.IllegalAccessException;

}
