package com.viaversion.viaversion.libs.kyori.adventure.sound;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/sound/Sound$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Sound$Builder implements com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(java.util.function.Supplier arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder source(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder source(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source$Provider arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder volume(float arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder pitch(float arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder seed(long arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder seed(java.util.OptionalLong arg0);

}
