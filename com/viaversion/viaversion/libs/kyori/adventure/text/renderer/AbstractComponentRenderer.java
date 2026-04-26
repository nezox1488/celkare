package com.viaversion.viaversion.libs.kyori.adventure.text.renderer;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/renderer/AbstractComponentRenderer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractComponentRenderer implements com.viaversion.viaversion.libs.kyori.adventure.text.renderer.ComponentRenderer {

    // ========== МЕТОДЫ ==========

    public AbstractComponentRenderer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component render(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.lang.Object arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.renderText, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.renderTranslatable, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.renderKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.renderScore, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.renderSelector и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderBlockNbt(com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderEntityNbt(com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderStorageNbt(com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderKeybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderScore(com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderSelector(com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderText(com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent arg0, java.lang.Object arg1);

    protected abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component renderTranslatable(com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent arg0, java.lang.Object arg1);

}
