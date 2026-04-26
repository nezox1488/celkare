package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/StyleSerializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class StyleSerializer extends com.viaversion.viaversion.libs.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] DECORATIONS;
    static final java.lang.String FONT = "font";
    static final java.lang.String COLOR = "color";
    static final java.lang.String INSERTION = "insertion";
    static final java.lang.String CLICK_EVENT = "clickEvent";
    static final java.lang.String CLICK_EVENT_ACTION = "action";
    static final java.lang.String CLICK_EVENT_VALUE = "value";
    static final java.lang.String HOVER_EVENT = "hoverEvent";
    static final java.lang.String HOVER_EVENT_ACTION = "action";
    static final java.lang.String HOVER_EVENT_CONTENTS = "contents";
    static final java.lang.String HOVER_EVENT_VALUE = "value";
    private final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer legacyHover;
    private final boolean emitLegacyHover;
    private final com.viaversion.viaversion.libs.gson.Gson gson;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static com.viaversion.viaversion.libs.gson.TypeAdapter create(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer arg0, boolean arg1, com.viaversion.viaversion.libs.gson.Gson arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.nullSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private StyleSerializer(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer arg0, boolean arg1, com.viaversion.viaversion.libs.gson.Gson arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.gson.TypeAdapter.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.legacyHover, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.emitLegacyHover, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.gson
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 285
        // Строковые константы: "font", "color", "insertion" и еще 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.beginObject, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.gson.stream.JsonReader.hasNext, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextName, java.lang.String.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.KEY_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.COLOR_WRAPPER_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorWrapper.color, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.TextColorWrapper.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean readBoolean(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "Token of type ", " cannot be interpreted as a bo..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonReader.peek, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextBoolean, com.viaversion.viaversion.libs.gson.stream.JsonReader.nextString, java.lang.Boolean.parseBoolean, java.lang.StringBuilder.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.stream.JsonToken.BOOLEAN, com.viaversion.viaversion.libs.gson.stream.JsonToken.STRING, com.viaversion.viaversion.libs.gson.stream.JsonToken.NUMBER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Object legacyHoverEventContents(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.decoder, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer.deserializeShowEntity, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer.deserializeShowItem, com.viaversion.viaversion.libs.gson.JsonParseException.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action.SHOW_TEXT, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.legacyHover, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action.SHOW_ENTITY, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action.SHOW_ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Decoder decoder() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Encoder encoder() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) throws java.io.IOException {
        // Байткод инструкций: 243
        // Строковые константы: "color", "insertion", "clickEvent" и еще 8
        // Вызовы методов: com.viaversion.viaversion.libs.gson.stream.JsonWriter.beginObject, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration, com.viaversion.viaversion.libs.kyori.adventure.util.Index.key, java.lang.AssertionError.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.name и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.DECORATIONS, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.NOT_SET, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration.NAMES, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.$assertionsDisabled, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void serializeLegacyHoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent arg0, com.viaversion.viaversion.libs.gson.stream.JsonWriter arg1) throws java.io.IOException {
        // Байткод инструкций: 76
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent.action, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent.value, com.viaversion.viaversion.libs.gson.Gson.toJson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.encoder, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer.serializeShowEntity и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action.SHOW_TEXT, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.COMPONENT_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.legacyHover, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$Action.SHOW_ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.libs.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.libs.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String lambda$encoder$1(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) throws com.viaversion.viaversion.libs.gson.JsonParseException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson.toJson
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.COMPONENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.Component lambda$decoder$0(java.lang.String arg0) throws com.viaversion.viaversion.libs.gson.JsonParseException {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.Gson.fromJson
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.COMPONENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
