package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/LegacyHoverEventSerializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface LegacyHoverEventSerializer {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem deserializeShowItem(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) throws java.io.IOException;

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity deserializeShowEntity(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Decoder arg1) throws java.io.IOException;

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component serializeShowItem(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowItem arg0) throws java.io.IOException;

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component serializeShowEntity(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent$ShowEntity arg0, com.viaversion.viaversion.libs.kyori.adventure.util.Codec$Encoder arg1) throws java.io.IOException;

}
