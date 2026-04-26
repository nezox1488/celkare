package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/TextDecorationAndState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TextDecorationAndState implements com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration decoration();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State state();

    public void styleApply(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecorationAndState.decoration, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecorationAndState.state, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "decoration", "state"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecorationAndState.decoration, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecorationAndState.state, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
