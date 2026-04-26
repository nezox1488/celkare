package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/TextColorSerializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextColorSerializer extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.gson.TypeAdapter INSTANCE;
    static final com.viaversion.viaversion.libs.gson.TypeAdapter DOWNSAMPLE_COLOR;
    private final boolean downsampleColor;

    // ========== МЕТОДЫ ==========

    private TextColorSerializer(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.downsampleColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.Index.key, com.viaversion.viaversion.libs.gson.stream.JsonWriter.value, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.nearestTo, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.asUpperCaseHexString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.NAMES, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.downsampleColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String asUpperCaseHexString(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "#%06X"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value, java.lang.Integer.valueOf, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.fromString, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.nearestTo
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.downsampleColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor fromString(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "#"
        // Вызовы методов: java.lang.String.startsWith, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.fromHexString, com.viaversion.viaversion.libs.kyori.adventure.util.Index.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorSerializer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
