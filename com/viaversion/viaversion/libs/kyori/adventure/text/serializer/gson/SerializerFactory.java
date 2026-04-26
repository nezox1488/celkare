package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/SerializerFactory.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SerializerFactory implements com.viaversion.viaversion.libs.gson.TypeAdapterFactory {

    // ========== ПОЛЯ ==========
    static final java.lang.Class KEY_TYPE;
    static final java.lang.Class COMPONENT_TYPE;
    static final java.lang.Class STYLE_TYPE;
    static final java.lang.Class CLICK_ACTION_TYPE;
    static final java.lang.Class HOVER_ACTION_TYPE;
    static final java.lang.Class SHOW_ITEM_TYPE;
    static final java.lang.Class SHOW_ENTITY_TYPE;
    static final java.lang.Class COLOR_WRAPPER_TYPE;
    static final java.lang.Class COLOR_TYPE;
    static final java.lang.Class TEXT_DECORATION_TYPE;
    static final java.lang.Class BLOCK_NBT_POS_TYPE;
    private final boolean downsampleColors;
    private final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer legacyHoverSerializer;
    private final boolean emitLegacyHover;

    // ========== МЕТОДЫ ==========

    SerializerFactory(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.downsampleColors, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.legacyHoverSerializer, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.emitLegacyHover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.TypeAdapter create(com.viaversion.viaversion.libs.gson.Gson arg0, com.viaversion.viaversion.libs.gson.reflect.TypeToken arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getRawType, java.lang.Class.isAssignableFrom, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ComponentSerializerImpl.create, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.StyleSerializer.create, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.ShowItemSerializer.create и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.COMPONENT_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.KEY_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.KeySerializer.INSTANCE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.STYLE_TYPE, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.SerializerFactory.legacyHoverSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
