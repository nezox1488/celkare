package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/ComponentSerializerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ComponentSerializerImpl extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    static final java.lang.String TEXT = "text";
    static final java.lang.String TRANSLATE = "translate";
    static final java.lang.String TRANSLATE_WITH = "with";
    static final java.lang.String SCORE = "score";
    static final java.lang.String SCORE_NAME = "name";
    static final java.lang.String SCORE_OBJECTIVE = "objective";
    static final java.lang.String SCORE_VALUE = "value";
    static final java.lang.String SELECTOR = "selector";
    static final java.lang.String KEYBIND = "keybind";
    static final java.lang.String EXTRA = "extra";
    static final java.lang.String NBT = "nbt";
    static final java.lang.String NBT_INTERPRET = "interpret";
    static final java.lang.String NBT_BLOCK = "block";
    static final java.lang.String NBT_ENTITY = "entity";
    static final java.lang.String NBT_STORAGE = "storage";
    static final java.lang.String SEPARATOR = "separator";
    static final java.lang.reflect.Type COMPONENT_LIST_TYPE;
    private final com.viaversion.viaversion.libs.gson.Gson gson;

    // ========== МЕТОДЫ ==========

    static com.viaversion.viaversion.libs.gson.TypeAdapter create(com.viaversion.viaversion.libs.gson.Gson arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ComponentSerializerImpl(com.viaversion.viaversion.libs.gson.Gson arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 443
        // Строковые константы: "text", "translate", "with" и еще 14
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.readString, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.gson.stream.JsonReader.beginArray, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.stream.JsonToken.BOOLEAN, com.viaversion.viaversion.libs.gson.stream.JsonToken.BEGIN_ARRAY, com.viaversion.viaversion.libs.gson.stream.JsonToken.BEGIN_OBJECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String readString(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "Token of type ", " cannot be interpreted as a st..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextBoolean, java.lang.String.valueOf, java.lang.StringBuilder.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER, com.viaversion.viaversion.libs.gson.stream.JsonToken.BOOLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder nbt(com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder arg0, java.lang.String arg1, boolean arg2, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder.nbtPath, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder.interpret, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) throws java.io.IOException {
        // Байткод инструкций: 286
        // Строковые константы: "extra", "text", "translate" и еще 12
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginObject, com.viaversion.viaversion.libs.kyori.adventure.text.Component.hasStyling, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.gson.Gson.toJsonTree, com.viaversion.viaversion.libs.gson.JsonElement.isJsonObject и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.STYLE_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.COMPONENT_LIST_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.BLOCK_NBT_POS_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.KEY_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void serializeSeparator(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "separator"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.name, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.gson.JsonParseException notSureHowToDeserialize(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Don't know how to turn ", " into a Component"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.gson.JsonParseException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException notSureHowToSerialize(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Don't know how to serialize ", " as a Component"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
