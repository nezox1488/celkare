package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/StyleGetter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface StyleGetter {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.key.Key font();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color();

    public boolean hasDecoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter.decoration
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0);

    public java.util.Map decorations() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.EnumMap.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter.decoration, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.DecorationMap.DECORATIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent clickEvent();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent hoverEvent();

    public abstract java.lang.String insertion();

}
