package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/TranslatableComponent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TranslatableComponent implements com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent, com.viaversion.viaversion.libs.kyori.adventure.text.ScopedComponent {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String key();

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent key(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent key(java.lang.String arg0);

    public abstract java.util.List args();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent args(java.util.List arg0);

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 21
        // Строковые константы: "key", "args"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.key, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.args, java.util.stream.Stream.of, com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent.examinableProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
