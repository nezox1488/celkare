package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/AbstractComponentBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractComponentBuilder implements com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder {

    // ========== ПОЛЯ ==========
    protected java.util.List children;
    private com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style;
    private com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder styleBuilder;

    // ========== МЕТОДЫ ==========

    protected AbstractComponentBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractComponentBuilder(com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent.children, java.util.List.isEmpty, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "component"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.prepareChildren, java.util.Objects.requireNonNull, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.Component[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "components", "components[?]", "components[?]"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.prepareChildren, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder append(java.lang.Iterable arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "components", "components[?]", "components[?]"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void prepareChildren() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder applyDeep(java.util.function.Consumer arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.apply, java.util.Collections.emptyList, java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mapChildren(java.util.function.Function arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "mappedChild"
        // Вызовы методов: java.util.Collections.emptyList, java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, java.util.function.Function.apply
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mapChildrenDeep(java.util.function.Function arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "mappedChild"
        // Вызовы методов: java.util.Collections.emptyList, java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, java.util.function.Function.apply и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List children() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder style(java.util.function.Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder insertion(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.util.Set arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "component"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder resetStyle() {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder styleBuilder() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.toBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean hasStyle() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.viaversion.viaversion.libs.kyori.adventure.text.format.Style buildStyle() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.build, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.styleBuilder, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
