package com.viaversion.viaversion.libs.kyori.adventure.text.renderer;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/renderer/TranslatableComponentRenderer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class TranslatableComponentRenderer extends com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer {

    // ========== ПОЛЯ ==========
    private static final java.util.Set MERGES;

    // ========== МЕТОДЫ ==========

    public TranslatableComponentRenderer() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.renderer.AbstractComponentRenderer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer usingTranslationSource(com.viaversion.viaversion.libs.kyori.adventure.translation.Translator arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "source"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.text.MessageFormat translate(java.lang.String arg0, java.lang.Object arg1);

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderBlockNbt(com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.blockNBT, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.nbt, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent.pos, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$Builder.pos, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderEntityNbt(com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.entityNBT, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.nbt, com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent.selector, com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent$Builder.selector, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderStorageNbt(com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.storageNBT, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.nbt, com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent.storage, com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent$Builder.storage, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder nbt(java.lang.Object arg0, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder arg1, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponent arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponent.nbtPath, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder.nbtPath, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponent.interpret, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponentBuilder.interpret, com.viaversion.viaversion.libs.kyori.adventure.text.NBTComponent.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderKeybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent.keybind, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$Builder.keybind, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderScore(com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.score, com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent.name, com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent$Builder.name, com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent.objective, com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent$Builder.objective
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderSelector(com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.selector, com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent.pattern, com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent$Builder.pattern, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderText(com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent.content, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.content, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyleAndOptionallyDeepRender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.Component renderTranslatable(com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent arg0, java.lang.Object arg1) {
        // Байткод инструкций: 160
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.key, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.translate, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder.key, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.args и другие...
        // Доступ к полям: java.text.MessageFormat$Field.ARGUMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent mergeStyleAndOptionallyDeepRender(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.mergeStyle, com.viaversion.viaversion.libs.kyori.adventure.text.Component.children, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.optionallyRenderChildrenAppendAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent optionallyRenderChildrenAppendAndBuild(java.util.List arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.List.isEmpty, java.util.List.forEach, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.mergeStyle, com.viaversion.viaversion.libs.kyori.adventure.text.Component.clickEvent, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.clickEvent, com.viaversion.viaversion.libs.kyori.adventure.text.Component.hoverEvent, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent.withRenderedValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.MERGES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$optionallyRenderChildrenAppendAndBuild$0(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0, java.lang.Object arg1, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.render, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
