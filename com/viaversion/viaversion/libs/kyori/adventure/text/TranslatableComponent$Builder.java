package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/TranslatableComponent$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TranslatableComponent$Builder implements com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder {

    // ========== МЕТОДЫ ==========

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder key(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder key(java.lang.String arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(java.util.List arg0);

}
