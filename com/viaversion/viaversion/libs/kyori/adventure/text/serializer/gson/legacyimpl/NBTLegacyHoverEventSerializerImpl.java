package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/legacyimpl/NBTLegacyHoverEventSerializerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class NBTLegacyHoverEventSerializerImpl implements com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl INSTANCE;
    private static final com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO SNBT_IO;
    private static final com.viaversion.viaversion.libs.kyori.adventure.util.Codec SNBT_CODEC;
    static final java.lang.String ITEM_TYPE = "id";
    static final java.lang.String ITEM_COUNT = "Count";
    static final java.lang.String ITEM_TAG = "tag";
    static final java.lang.String ENTITY_NAME = "name";
    static final java.lang.String ENTITY_TYPE = "type";
    static final java.lang.String ENTITY_ID = "id";

    // ========== МЕТОДЫ ==========

    private NBTLegacyHoverEventSerializerImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem deserializeShowItem(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "tag", "id", "Count"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.assertTextComponent, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent.content, com.viaversion.viaversion.libs.kyori.adventure.util.Codec.decode, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getCompound, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.SNBT_CODEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity deserializeShowEntity(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Decoder arg1) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "type", "id", "name"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.assertTextComponent, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent.content, com.viaversion.viaversion.libs.kyori.adventure.util.Codec.decode, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getString, com.viaversion.viaversion.libs.kyori.adventure.key.Key.key
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.SNBT_CODEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void assertTextComponent(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Legacy events must be single C..."
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.children, java.util.List.isEmpty, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component serializeShowItem(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "id", "Count", "tag"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.builder, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem.item, com.viaversion.viaversion.libs.kyori.adventure.key.Key.asString, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder.putString, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem.count
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.SNBT_CODEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component serializeShowEntity(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity arg0, com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Encoder arg1) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "id", "type", "name"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.builder, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity.id, java.util.UUID.toString, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder.putString, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity.type
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.legacyimpl.NBTLegacyHoverEventSerializerImpl.SNBT_CODEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
