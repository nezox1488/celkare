package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/StyleSetter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface StyleSetter {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decoration
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.EnumMap.<init>, java.util.Map.put, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decorations
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.byBoolean, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Map arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Set arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Set.stream, java.util.function.Function.identity, java.util.stream.Collectors.toMap, java.util.stream.Stream.collect, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0);

    private static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State lambda$decorations$0(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.byBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
