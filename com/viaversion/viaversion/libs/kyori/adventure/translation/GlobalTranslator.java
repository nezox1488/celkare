package com.viaversion.viaversion.libs.kyori.adventure.translation;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/translation/GlobalTranslator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GlobalTranslator implements com.viaversion.viaversion.libs.kyori.adventure.translation.Translator, com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslator translator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslator get() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer renderer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.INSTANCE, com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslatorImpl.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.Component render(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.translation.GlobalTranslator.renderer, com.viaversion.viaversion.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Iterable sources();

    public abstract boolean addSource(com.viaversion.viaversion.libs.kyori.adventure.translation.Translator arg0);

    public abstract boolean removeSource(com.viaversion.viaversion.libs.kyori.adventure.translation.Translator arg0);

}
