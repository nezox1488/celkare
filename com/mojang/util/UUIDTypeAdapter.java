package com.mojang.util;

// Декомпилировано с демаппингом из: com/mojang/util/UUIDTypeAdapter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class UUIDTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== МЕТОДЫ ==========

    public UUIDTypeAdapter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String fromUUID(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "-", ""
        // Вызовы методов: java.util.UUID.toString, java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.UUID fromString(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "(\w{8})(\w{4})(\w{4})(\w{4})(\...", "$1-$2-$3-$4-$5"
        // Вызовы методов: java.lang.String.replaceFirst, java.util.UUID.fromString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.util.UUID arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.util.UUIDTypeAdapter.fromUUID, com.google.gson.stream.JsonWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.stream.JsonReader.nextString, com.mojang.util.UUIDTypeAdapter.fromString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.util.UUIDTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.util.UUIDTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
