package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/ComponentBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ComponentBuilder implements com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder, com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilderApplicable, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike, com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.Component[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(java.lang.Iterable arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder appendNewline() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.newline, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder appendSpace() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.space, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder apply(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder applyDeep(java.util.function.Consumer arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mapChildren(java.util.function.Function arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mapChildrenDeep(java.util.function.Function arg0);

    public abstract java.util.List children();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder style(java.util.function.Consumer arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorations(java.util.Set arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decoration
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.byBoolean, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorations(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder insertion(java.lang.String arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.all, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.mergeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.merges, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.mergeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.util.Set arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder resetStyle();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent build();

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder applicableApply(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilderApplicable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilderApplicable.componentBuilderApply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void componentBuilderApply(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component asComponent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter decorations(java.util.Set arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter decorations(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.MutableStyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Set arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
