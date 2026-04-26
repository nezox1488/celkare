package com.mojang.util;

// Декомпилировано с демаппингом из: com/mojang/util/ByteBufferTypeAdapter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteBufferTypeAdapter extends com.google.gson.TypeAdapter {

    // ========== МЕТОДЫ ==========

    public ByteBufferTypeAdapter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.nio.ByteBuffer arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Base64.getEncoder, java.nio.ByteBuffer.array, java.util.Base64$Encoder.encodeToString, com.google.gson.stream.JsonWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Malformed base64 string"
        // Вызовы методов: java.util.Base64.getDecoder, com.google.gson.stream.JsonReader.nextString, java.util.Base64$Decoder.decode, java.nio.ByteBuffer.wrap, com.google.gson.JsonParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.util.ByteBufferTypeAdapter.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.util.ByteBufferTypeAdapter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
