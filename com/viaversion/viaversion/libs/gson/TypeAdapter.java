package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/TypeAdapter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class TypeAdapter {

    // ========== МЕТОДЫ ==========

    public TypeAdapter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException;

    public final void toJson(java.io.Writer arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.viaversion.viaversion.libs.gson.TypeAdapter nullSafe() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toJson(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.StringWriter.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.toJson, com.viaversion.viaversion.libs.gson.JsonIOException.<init>, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.viaversion.viaversion.libs.gson.JsonElement toJsonTree(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeWriter.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.write, com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeWriter.get, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException;

    public final java.lang.Object fromJson(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object fromJson(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.StringReader.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.fromJson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object fromJsonTree(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.bind.JsonTreeReader.<init>, com.viaversion.viaversion.libs.gson.TypeAdapter.read, com.viaversion.viaversion.libs.gson.JsonIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
